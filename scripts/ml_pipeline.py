"""Distributed Spark ML pipeline for crash injury severity prediction."""

import argparse
import csv
import os
import shutil
from typing import Dict, Iterable, List, NamedTuple, Sequence, Tuple

from pyspark.ml import Pipeline
from pyspark.ml.classification import (
    LogisticRegression,
    RandomForestClassifier,
)
from pyspark.ml.evaluation import MulticlassClassificationEvaluator
from pyspark.ml.feature import (
    Imputer,
    MinMaxScaler,
    OneHotEncoder,
    StringIndexer,
    VectorAssembler,
)
from pyspark.ml.tuning import (
    CrossValidator,
    ParamGridBuilder,
)
from pyspark.sql import DataFrame, SparkSession
from pyspark.sql import functions as func
from pyspark.sql.column import Column
from pyspark.sql.types import DoubleType


TARGET_COLUMN = "MOST_SEVERE_INJURY"
ID_COLUMN = "CRASH_RECORD_ID"
ModelSpec = Tuple[str, object, List[Dict[object, object]]]

CRASH_NUMERIC_COLUMNS = [
    "POSTED_SPEED_LIMIT",
    "LANE_CNT",
    "BEAT_OF_OCCURRENCE",
    "NUM_UNITS",
    "CRASH_HOUR",
    "CRASH_DAY_OF_WEEK",
    "CRASH_MONTH",
    "LATITUDE",
    "LONGITUDE",
]

CRASH_CATEGORICAL_COLUMNS = [
    "TRAFFIC_CONTROL_DEVICE",
    "DEVICE_CONDITION",
    "WEATHER_CONDITION",
    "LIGHTING_CONDITION",
    "FIRST_CRASH_TYPE",
    "TRAFFICWAY_TYPE",
    "ALIGNMENT",
    "ROADWAY_SURFACE_COND",
    "ROAD_DEFECT",
    "REPORT_TYPE",
    "DAMAGE",
    "INTERSECTION_RELATED_I",
    "NOT_RIGHT_OF_WAY_I",
    "HIT_AND_RUN_I",
    "WORK_ZONE_I",
    "WORK_ZONE_TYPE",
    "WORKERS_PRESENT_I",
    "PRIM_CONTRIBUTORY_CAUSE",
]

DROPPED_COLUMNS = [
    "CRASH_RECORD_ID",
    "CRASH_DATE",
    "DATE_POLICE_NOTIFIED",
    "STREET_NO",
    "STREET_DIRECTION",
    "STREET_NAME",
    "LOCATION",
    "CRASH_TYPE",
    "INJURIES_TOTAL",
    "INJURIES_FATAL",
    "INJURIES_INCAPACITATING",
    "INJURIES_NON_INCAPACITATING",
    "INJURIES_REPORTED_NOT_EVIDENT",
    "INJURIES_NO_INDICATION",
    "INJURIES_UNKNOWN",
]


def parse_args() -> argparse.Namespace:
    """Parse command-line options."""
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--crashes-path",
        default="/user/team33/project/warehouse/traffic_crashes_crashes",
        help="HDFS Parquet path for crash-level records.",
    )
    parser.add_argument(
        "--vehicles-path",
        default="/user/team33/project/warehouse/traffic_crashes_vehicles",
        help="HDFS Parquet path for vehicle-level records.",
    )
    parser.add_argument(
        "--people-path",
        default="/user/team33/project/warehouse/traffic_crashes_people",
        help="HDFS Parquet path for person-level records.",
    )
    parser.add_argument(
        "--output-dir",
        default="output/ml",
        help="Local directory for small CSV and Markdown evaluation outputs.",
    )
    parser.add_argument(
        "--model-dir",
        default="/user/team33/project/models",
        help="HDFS directory where best PipelineModels are saved (model1, model2 subdirs).",
    )
    parser.add_argument(
        "--modeling-data-path",
        default="/user/team33/project/ml/modeling_dataset",
        help="HDFS path for the final crash-level modeling dataset.",
    )
    parser.add_argument(
        "--train-data-path",
        default="/user/team33/project/data/train",
        help="HDFS path for the training split (saved as JSON).",
    )
    parser.add_argument(
        "--test-data-path",
        default="/user/team33/project/data/test",
        help="HDFS path for the test split (saved as JSON).",
    )
    parser.add_argument(
        "--predictions-dir",
        default="/user/team33/project/output",
        help="HDFS directory for per-model prediction CSVs.",
    )
    parser.add_argument(
        "--evaluation-path",
        default="/user/team33/project/output/evaluation",
        help="HDFS path for the model evaluation comparison CSV.",
    )
    parser.add_argument("--seed", type=int, default=33)
    parser.add_argument("--folds", type=int, default=3)
    parser.add_argument("--sample-fraction", type=float, default=1.0)
    parser.add_argument("--parallelism", type=int, default=3)
    return parser.parse_args()


def build_spark() -> SparkSession:
    """Create a Spark session configured for the YARN project pipeline."""
    return (
        SparkSession.builder.appName("TrafficCrashSeverityML")
        .enableHiveSupport()
        .config("spark.sql.shuffle.partitions", "48")
        .getOrCreate()
    )


def read_parquet(spark: SparkSession, path: str) -> DataFrame:
    """Read a Parquet table from HDFS."""
    dataframe = spark.read.parquet(path)
    for column in dataframe.columns:
        dataframe = dataframe.withColumnRenamed(column, column.upper())
    return dataframe


def flag(column_name: str, value: str = "Y") -> Column:
    """Convert project yes/no flags to numeric indicators."""
    normalized = func.upper(func.coalesce(func.col(column_name), func.lit("")))
    return func.when(normalized == value, 1.0).otherwise(0.0)


def build_vehicle_features(vehicles: DataFrame) -> DataFrame:
    """Aggregate vehicle rows into crash-level vehicle features."""
    return vehicles.groupBy(ID_COLUMN).agg(
        func.count("*").cast(DoubleType()).alias("vehicle_rows"),
        func.countDistinct("VEHICLE_ID").cast(DoubleType()).alias("vehicle_count"),
        func.sum(func.coalesce(func.col("NUM_PASSENGERS"), func.lit(0.0))).alias(
            "total_passengers"
        ),
        func.avg("OCCUPANT_CNT").alias("avg_occupant_count"),
        func.avg("VEHICLE_YEAR").alias("avg_vehicle_year"),
        func.max(flag("EXCEED_SPEED_LIMIT_I")).alias("has_speeding_vehicle"),
        func.max(flag("TOWED_I")).alias("has_towed_vehicle"),
        func.max(flag("FIRE_I")).alias("has_vehicle_fire"),
    )


def build_people_features(people: DataFrame) -> DataFrame:
    """Aggregate person rows into crash-level person features."""
    age = func.col("AGE")
    return people.groupBy(ID_COLUMN).agg(
        func.count("*").cast(DoubleType()).alias("people_count"),
        func.avg(age).alias("avg_person_age"),
        func.sum(func.when(age < 18, 1.0).otherwise(0.0)).alias("minor_count"),
        func.sum(func.when(age >= 65, 1.0).otherwise(0.0)).alias("senior_count"),
        func.sum(
            func.when(func.upper(func.col("SEX")) == "M", 1.0).otherwise(0.0)
        ).alias("male_count"),
        func.sum(
            func.when(func.upper(func.col("SEX")) == "F", 1.0).otherwise(0.0)
        ).alias("female_count"),
        func.sum(
            func.when(
                func.upper(func.col("PERSON_TYPE")) == "DRIVER", 1.0
            ).otherwise(0.0)
        ).alias("driver_count"),
        func.max(
            func.when(
                func.upper(func.col("BAC_RESULT")) == "TEST PERFORMED, POSITIVE",
                1.0,
            ).otherwise(0.0)
        ).alias("has_positive_bac"),
    )


def build_modeling_dataset(
    crashes: DataFrame,
    vehicles: DataFrame,
    people: DataFrame,
) -> Tuple[DataFrame, List[str], List[str]]:
    """Build the final crash-level modeling dataset from linked tables."""
    vehicle_features = build_vehicle_features(vehicles)
    people_features = build_people_features(people)

    joined = crashes.join(vehicle_features, ID_COLUMN, "left").join(
        people_features, ID_COLUMN, "left"
    )
    aggregate_numeric = [
        column
        for column in joined.columns
        if column not in crashes.columns and column != ID_COLUMN
    ]
    numeric_columns = CRASH_NUMERIC_COLUMNS + sorted(aggregate_numeric)

    selected_columns = [ID_COLUMN, TARGET_COLUMN] + CRASH_CATEGORICAL_COLUMNS + numeric_columns
    selected_existing = [
        func.col(column) for column in selected_columns if column in joined.columns
    ]
    modeling = joined.select(*selected_existing)
    modeling = modeling.filter(func.col(TARGET_COLUMN).isNotNull())
    modeling = modeling.filter(func.length(func.trim(func.col(TARGET_COLUMN))) > 0)

    for column in CRASH_CATEGORICAL_COLUMNS:
        if column in modeling.columns:
            modeling = modeling.withColumn(
                column,
                func.coalesce(func.col(column).cast("string"), func.lit("UNKNOWN")),
            )

    for column in numeric_columns:
        if column in modeling.columns:
            modeling = modeling.withColumn(column, func.col(column).cast(DoubleType()))

    available_numeric = [column for column in numeric_columns if column in modeling.columns]
    available_categorical = [
        column for column in CRASH_CATEGORICAL_COLUMNS if column in modeling.columns
    ]
    modeling = modeling.fillna(0.0, subset=available_numeric)
    return modeling, available_numeric, available_categorical


def preprocessing_stages(
    numeric_columns: Sequence[str],
    categorical_columns: Sequence[str],
) -> Tuple[List[object], List[str]]:
    """Create reusable Spark ML preprocessing stages."""
    label_indexer = StringIndexer(
        inputCol=TARGET_COLUMN,
        outputCol="label",
        handleInvalid="skip",
        stringOrderType="frequencyDesc",
    )
    categorical_indexers = [
        StringIndexer(
            inputCol=column,
            outputCol=f"{column}_idx",
            handleInvalid="keep",
            stringOrderType="frequencyDesc",
        )
        for column in categorical_columns
    ]
    encoder = OneHotEncoder(
        inputCols=[f"{column}_idx" for column in categorical_columns],
        outputCols=[f"{column}_vec" for column in categorical_columns],
        dropLast=False,
    )
    imputer_outputs = [f"{column}_imputed" for column in numeric_columns]
    imputer = Imputer(
        inputCols=list(numeric_columns),
        outputCols=imputer_outputs,
        strategy="median",
    )
    assembler = VectorAssembler(
        inputCols=imputer_outputs + [f"{column}_vec" for column in categorical_columns],
        outputCol="raw_features",
        handleInvalid="keep",
    )
    scaler = MinMaxScaler(
        inputCol="raw_features",
        outputCol="features",
        min=0.0001,
        max=1.0,
    )
    return (
        [label_indexer] + categorical_indexers + [encoder, imputer, assembler, scaler],
        imputer_outputs,
    )


def model_specs() -> List[ModelSpec]:
    """Define the model families and their hyperparameter grids.

    Each grid varies at least 2 model-capacity hyperparameters (not training
    stopping criteria), per the project checklist.
    """
    random_forest = RandomForestClassifier(
        labelCol="label",
        featuresCol="features",
        seed=33,
        cacheNodeIds=True,
        featureSubsetStrategy="sqrt",
    )
    random_forest_grid = (
        ParamGridBuilder()
        .addGrid(random_forest.numTrees, [40, 70])
        .addGrid(random_forest.maxDepth, [6, 8])
        .build()
    )

    logistic_regression = LogisticRegression(
        labelCol="label",
        featuresCol="features",
        family="multinomial",
        maxIter=50,
    )
    logistic_regression_grid = (
        ParamGridBuilder()
        .addGrid(logistic_regression.regParam, [0.01, 0.1])
        .addGrid(logistic_regression.elasticNetParam, [0.0, 1.0])
        .build()
    )

    return [
        ("model1", random_forest, random_forest_grid),
        ("model2", logistic_regression, logistic_regression_grid),
    ]


def evaluate_predictions(predictions: DataFrame) -> Dict[str, float]:
    """Return required multiclass metrics on the held-out test split."""
    evaluator = MulticlassClassificationEvaluator(
        labelCol="label",
        predictionCol="prediction",
    )
    return {
        "accuracy": evaluator.setMetricName("accuracy").evaluate(predictions),
        "f1": evaluator.setMetricName("f1").evaluate(predictions),
        "weighted_precision": evaluator.setMetricName("weightedPrecision").evaluate(predictions),
        "weighted_recall": evaluator.setMetricName("weightedRecall").evaluate(predictions),
    }


def best_params(cv_model: object) -> str:
    """Format the selected hyperparameters from a CrossValidatorModel."""
    estimator_param_maps = cv_model.getEstimatorParamMaps()
    metrics = list(cv_model.avgMetrics)
    if not metrics:
        return ""
    best_index = max(range(len(metrics)), key=metrics.__getitem__)
    param_map = estimator_param_maps[best_index]
    sorted_params = sorted(param_map.items(), key=lambda item: item[0].name)
    return "; ".join(f"{param.name}={value}" for param, value in sorted_params)


def label_for_prediction(best_model: object, prediction: float) -> str:
    """Map a numeric prediction index back to the original injury class."""
    labels = best_model.stages[0].labels
    prediction_index = int(prediction)
    if 0 <= prediction_index < len(labels):
        return labels[prediction_index]
    return str(prediction)


def write_csv(path: str, rows: Iterable[Dict[str, object]], fieldnames: Sequence[str]) -> None:
    """Write a small local CSV file."""
    with open(path, "w", newline="", encoding="utf-8") as csv_file:
        writer = csv.DictWriter(csv_file, fieldnames=fieldnames)
        writer.writeheader()
        writer.writerows(rows)


def reset_local_dir(path: str) -> None:
    """Create a clean local output directory."""
    if os.path.exists(path):
        shutil.rmtree(path)
    os.makedirs(path, exist_ok=True)


def write_summary(output_dir: str, rows: List[Dict[str, object]], feature_count: int) -> None:
    """Write a concise Markdown summary for the report/dashboard."""
    best = max(rows, key=lambda row: float(row["f1"]))
    path = os.path.join(output_dir, "README.MD")
    with open(path, "w", encoding="utf-8") as summary_file:
        summary_file.write("# ML Results\n\n")
        summary_file.write(
            "Task: multiclass classification of `MOST_SEVERE_INJURY` "
            "at crash level.\n\n"
        )
        summary_file.write(
            f"Best model by weighted F1: `{best['model']}` "
            f"with F1={float(best['f1']):.4f} "
        )
        summary_file.write(f"and accuracy={float(best['accuracy']):.4f}.\n\n")
        summary_file.write(
            "Final feature vector count before one-hot expansion: "
            f"{feature_count}.\n\n"
        )
        summary_file.write(
            "Dropped columns: direct identifiers, raw dates, high-cardinality "
            "street/location text, "
        )
        summary_file.write(
            "`CRASH_TYPE`, and all `INJURIES_*` columns. Injury counts and "
            "crash type leak the target, "
        )
        summary_file.write(
            "while IDs and street text do not generalize well in Spark ML "
            "models.\n\n"
        )
        summary_file.write(
            "Optimized hyperparameters: `model1` Random Forest tunes "
            "`numTrees` and `maxDepth`; `model2` Multinomial Logistic "
            "Regression tunes `regParam` and `elasticNetParam`. "
        )
        summary_file.write(
            "Each model is evaluated on 4 grid combinations (2×2) with "
            "3-fold cross-validation optimizing weighted F1.\n\n"
        )
        summary_file.write(
            "A prediction for one held-out crash sample is exported in "
            "`sample_prediction.csv`.\n"
        )


def save_model(model: object, model_dir: str, model_name: str) -> None:
    """Save a fitted Spark model to HDFS."""
    model.write().overwrite().save(f"{model_dir.rstrip('/')}/{model_name}")


def save_predictions(predictions: DataFrame, predictions_dir: str, model_name: str) -> None:
    """Persist (label, prediction) pairs as a single-partition CSV on HDFS."""
    output_path = f"{predictions_dir.rstrip('/')}/{model_name}_predictions"
    (
        predictions.select("label", "prediction")
        .coalesce(1)
        .write.mode("overwrite")
        .option("header", "true")
        .csv(output_path)
    )


def save_evaluation_comparison(
    spark: SparkSession,
    metric_rows: List[Dict[str, object]],
    evaluation_path: str,
) -> None:
    """Save the model-comparison Spark DataFrame to HDFS as a single CSV."""
    rows = [
        (
            str(row["model"]),
            float(row["accuracy"]),
            float(row["f1"]),
            float(row["weighted_precision"]),
            float(row["weighted_recall"]),
        )
        for row in metric_rows
    ]
    schema = ["model", "accuracy", "f1", "weighted_precision", "weighted_recall"]
    (
        spark.createDataFrame(rows, schema)
        .coalesce(1)
        .write.mode("overwrite")
        .option("header", "true")
        .csv(evaluation_path)
    )


def prepare_training_data(
    spark: SparkSession,
    args: argparse.Namespace,
) -> Tuple[DataFrame, DataFrame, DataFrame, List[str], List[str]]:
    """Read source tables and create cached train/test/sample datasets."""
    crashes = read_parquet(spark, args.crashes_path)
    vehicles = read_parquet(spark, args.vehicles_path)
    people = read_parquet(spark, args.people_path)
    modeling, numeric_columns, categorical_columns = build_modeling_dataset(
        crashes,
        vehicles,
        people,
    )

    if 0 < args.sample_fraction < 1:
        modeling = modeling.sample(False, args.sample_fraction, args.seed)

    modeling = modeling.cache()
    modeling.write.mode("overwrite").parquet(args.modeling_data_path)
    train_data, test_data = modeling.randomSplit([0.7, 0.3], seed=args.seed)
    train_data = train_data.cache()
    test_data = test_data.cache()
    train_data.write.mode("overwrite").json(args.train_data_path)
    test_data.write.mode("overwrite").json(args.test_data_path)
    return (
        train_data,
        test_data,
        test_data.orderBy(ID_COLUMN).limit(1).cache(),
        numeric_columns,
        categorical_columns,
    )


def build_sample_prediction_row(
    model_name: str,
    best_model: object,
    sample_data: DataFrame,
) -> Dict[str, object]:
    """Build one sample-prediction result row for a fitted model."""
    sample_prediction = best_model.transform(sample_data).select(
        ID_COLUMN,
        TARGET_COLUMN,
        "prediction",
    ).first()
    if sample_prediction is None:
        return {}
    return {
        "model": model_name,
        "crash_record_id": sample_prediction[ID_COLUMN],
        "actual_injury": sample_prediction[TARGET_COLUMN],
        "predicted_injury": label_for_prediction(
            best_model,
            sample_prediction["prediction"],
        ),
        "prediction_index": sample_prediction["prediction"],
    }


class TrainingContext(NamedTuple):
    """Bundle of inputs shared across all model training calls."""

    args: argparse.Namespace
    train_data: DataFrame
    test_data: DataFrame
    sample_data: DataFrame
    stages: Sequence[object]
    evaluator: MulticlassClassificationEvaluator


def _build_metric_row(
    model_name: str,
    metrics: Dict[str, float],
    cv_model: object,
    param_grid: List[Dict[object, object]],
    folds: int,
) -> Dict[str, object]:
    """Build the metric CSV row for a fitted CV model."""
    return {
        "model": model_name,
        "accuracy": metrics["accuracy"],
        "f1": metrics["f1"],
        "weighted_precision": metrics["weighted_precision"],
        "weighted_recall": metrics["weighted_recall"],
        "cv_best_params": best_params(cv_model),
        "cv_param_combinations": len(param_grid),
        "cv_folds": folds,
    }


def fit_and_evaluate_model(
    context: TrainingContext,
    model_spec: ModelSpec,
) -> Tuple[Dict[str, object], Dict[str, object]]:
    """Fit one model spec, save it, and return metric/sample rows."""
    model_name, estimator, param_grid = model_spec
    pipeline = Pipeline(stages=list(context.stages) + [estimator])
    cross_validator = CrossValidator(
        estimator=pipeline,
        estimatorParamMaps=param_grid,
        evaluator=context.evaluator,
        numFolds=context.args.folds,
        seed=context.args.seed,
        parallelism=context.args.parallelism,
    )
    cv_model = cross_validator.fit(context.train_data)
    predictions = cv_model.transform(context.test_data)
    metrics = evaluate_predictions(predictions)
    save_model(cv_model.bestModel, context.args.model_dir, model_name)
    save_predictions(predictions, context.args.predictions_dir, model_name)
    metric_row = _build_metric_row(
        model_name,
        metrics,
        cv_model,
        param_grid,
        context.args.folds,
    )
    sample_row = build_sample_prediction_row(
        model_name,
        cv_model.bestModel,
        context.sample_data,
    )
    return metric_row, sample_row


def train_models(
    args: argparse.Namespace,
    train_data: DataFrame,
    test_data: DataFrame,
    sample_data: DataFrame,
    stages: Sequence[object],
) -> Tuple[List[Dict[str, object]], List[Dict[str, object]]]:
    """Train all configured model specs and collect their outputs."""
    context = TrainingContext(
        args=args,
        train_data=train_data,
        test_data=test_data,
        sample_data=sample_data,
        stages=stages,
        evaluator=MulticlassClassificationEvaluator(
            labelCol="label",
            predictionCol="prediction",
            metricName="f1",
        ),
    )
    metric_rows = []
    sample_rows = []
    for model_spec in model_specs():
        metric_row, sample_row = fit_and_evaluate_model(context, model_spec)
        metric_rows.append(metric_row)
        if sample_row:
            sample_rows.append(sample_row)
    return metric_rows, sample_rows


def write_outputs(
    args: argparse.Namespace,
    metric_rows: List[Dict[str, object]],
    sample_rows: List[Dict[str, object]],
    numeric_columns: Sequence[str],
    categorical_columns: Sequence[str],
) -> None:
    """Write all local ML result files."""
    write_csv(
        os.path.join(args.output_dir, "model_metrics.csv"),
        metric_rows,
        [
            "model",
            "accuracy",
            "f1",
            "weighted_precision",
            "weighted_recall",
            "cv_best_params",
            "cv_param_combinations",
            "cv_folds",
        ],
    )
    write_csv(
        os.path.join(args.output_dir, "sample_prediction.csv"),
        sample_rows,
        [
            "model",
            "crash_record_id",
            "actual_injury",
            "predicted_injury",
            "prediction_index",
        ],
    )
    write_csv(
        os.path.join(args.output_dir, "feature_columns.csv"),
        [{"feature_type": "numeric", "feature": column} for column in numeric_columns]
        + [
            {"feature_type": "categorical", "feature": column}
            for column in categorical_columns
        ],
        ["feature_type", "feature"],
    )
    write_csv(
        os.path.join(args.output_dir, "dropped_columns.csv"),
        [{"column": column} for column in DROPPED_COLUMNS],
        ["column"],
    )
    write_summary(
        args.output_dir,
        metric_rows,
        len(numeric_columns) + len(categorical_columns),
    )


def main() -> None:
    """Run feature engineering, model tuning, evaluation, and output export."""
    args = parse_args()
    spark = build_spark()
    reset_local_dir(args.output_dir)

    train_data, test_data, sample_data, numeric_columns, categorical_columns = (
        prepare_training_data(spark, args)
    )
    stages, _ = preprocessing_stages(numeric_columns, categorical_columns)
    metric_rows, sample_rows = train_models(
        args,
        train_data,
        test_data,
        sample_data,
        stages,
    )
    save_evaluation_comparison(spark, metric_rows, args.evaluation_path)
    write_outputs(
        args,
        metric_rows,
        sample_rows,
        numeric_columns,
        categorical_columns,
    )
    spark.stop()


if __name__ == "__main__":
    main()
