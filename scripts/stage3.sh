#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"

OUTPUT_DIR="${ML_OUTPUT_DIR:-$ROOT_DIR/output/ml}"
MODEL_DIR="${ML_MODEL_DIR:-/user/team33/project/models}"
MODELING_DATA_PATH="${ML_MODELING_DATA_PATH:-/user/team33/project/ml/modeling_dataset}"
TRAIN_DATA_PATH="${ML_TRAIN_DATA_PATH:-/user/team33/project/data/train}"
TEST_DATA_PATH="${ML_TEST_DATA_PATH:-/user/team33/project/data/test}"
PREDICTIONS_DIR="${ML_PREDICTIONS_DIR:-/user/team33/project/output}"
EVALUATION_PATH="${ML_EVALUATION_PATH:-/user/team33/project/output/evaluation}"
SAMPLE_FRACTION="${ML_SAMPLE_FRACTION:-1.0}"
FOLDS="${ML_CV_FOLDS:-3}"
PARALLELISM="${ML_CV_PARALLELISM:-3}"

LOCAL_MODELS_DIR="${ROOT_DIR}/models"
LOCAL_DATA_DIR="${ROOT_DIR}/data"
LOCAL_OUTPUT_DIR="${ROOT_DIR}/output"

if [[ -z "${HADOOP_CONF_DIR:-}" && -z "${YARN_CONF_DIR:-}" ]]; then
  for conf_dir in /etc/hadoop/conf /etc/hadoop/conf.empty /usr/local/hadoop/etc/hadoop; do
    if [[ -d "$conf_dir" ]]; then
      export HADOOP_CONF_DIR="$conf_dir"
      export YARN_CONF_DIR="$conf_dir"
      break
    fi
  done
fi

if [[ -z "${HADOOP_CONF_DIR:-}" && -z "${YARN_CONF_DIR:-}" ]]; then
  echo "[stage3] ERROR: set HADOOP_CONF_DIR or YARN_CONF_DIR before running Spark on YARN." >&2
  echo "[stage3] Example: export HADOOP_CONF_DIR=/etc/hadoop/conf" >&2
  exit 1
fi

echo "[stage3] Running distributed Spark ML pipeline on YARN"
echo "[stage3] ML sample fraction: $SAMPLE_FRACTION"
mkdir -p "$OUTPUT_DIR" "$LOCAL_MODELS_DIR" "$LOCAL_DATA_DIR" "$LOCAL_OUTPUT_DIR"

# Clean previous HDFS artifacts so the run is reproducible
hdfs dfs -rm -r -f "$MODELING_DATA_PATH" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$TRAIN_DATA_PATH" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$TEST_DATA_PATH" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$MODEL_DIR/model1" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$MODEL_DIR/model2" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$PREDICTIONS_DIR/model1_predictions" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$PREDICTIONS_DIR/model2_predictions" >/dev/null 2>&1 || true
hdfs dfs -rm -r -f "$EVALUATION_PATH" >/dev/null 2>&1 || true

spark-submit \
  --master yarn \
  --deploy-mode client \
  "$ROOT_DIR/scripts/ml_pipeline.py" \
  --output-dir "$OUTPUT_DIR" \
  --model-dir "$MODEL_DIR" \
  --modeling-data-path "$MODELING_DATA_PATH" \
  --train-data-path "$TRAIN_DATA_PATH" \
  --test-data-path "$TEST_DATA_PATH" \
  --predictions-dir "$PREDICTIONS_DIR" \
  --evaluation-path "$EVALUATION_PATH" \
  --sample-fraction "$SAMPLE_FRACTION" \
  --folds "$FOLDS" \
  --parallelism "$PARALLELISM"

echo "[stage3] Copying HDFS artifacts to local repository folders"

for mname in model1 model2; do
  rm -rf "$LOCAL_MODELS_DIR/$mname"
  hdfs dfs -get -f "$MODEL_DIR/$mname" "$LOCAL_MODELS_DIR/$mname"
done

rm -f "$LOCAL_DATA_DIR/train.json" "$LOCAL_DATA_DIR/test.json"
hdfs dfs -getmerge "$TRAIN_DATA_PATH" "$LOCAL_DATA_DIR/train.json"
hdfs dfs -getmerge "$TEST_DATA_PATH" "$LOCAL_DATA_DIR/test.json"

for mname in model1 model2; do
  rm -f "$LOCAL_OUTPUT_DIR/${mname}_predictions.csv"
  hdfs dfs -getmerge "$PREDICTIONS_DIR/${mname}_predictions" \
    "$LOCAL_OUTPUT_DIR/${mname}_predictions.csv"
done

rm -f "$LOCAL_OUTPUT_DIR/evaluation.csv"
hdfs dfs -getmerge "$EVALUATION_PATH" "$LOCAL_OUTPUT_DIR/evaluation.csv"

echo "[stage3] ML outputs:"
echo "[stage3]   - models:        $LOCAL_MODELS_DIR/{model1,model2}"
echo "[stage3]   - data splits:   $LOCAL_DATA_DIR/{train,test}.json"
echo "[stage3]   - predictions:   $LOCAL_OUTPUT_DIR/{model1,model2}_predictions.csv"
echo "[stage3]   - evaluation:    $LOCAL_OUTPUT_DIR/evaluation.csv"
echo "[stage3]   - extras:        $OUTPUT_DIR/"
