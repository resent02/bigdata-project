#!/bin/bash
set -euo pipefail

HDFS_BASE="/user/team33/project/hive/warehouse/mlstage3"

hdfs dfs -mkdir -p ${HDFS_BASE}/feature_columns
hdfs dfs -mkdir -p ${HDFS_BASE}/dropped_columns
hdfs dfs -mkdir -p ${HDFS_BASE}/model_metrics
hdfs dfs -mkdir -p ${HDFS_BASE}/sample_prediction

CSV_DIR="$HOME/bigdata-final-project/output/ml"

if [ ! -d "$CSV_DIR" ]; then

    echo "Directory does not exist: $CSV_DIR"

    exit 1

fi

echo "CSV directory exists:"

ls -lh "$CSV_DIR"

hdfs dfs -put -f "$CSV_DIR/feature_columns.csv"   ${HDFS_BASE}/feature_columns/
hdfs dfs -put -f "$CSV_DIR/dropped_columns.csv"   ${HDFS_BASE}/dropped_columns/
hdfs dfs -put -f "$CSV_DIR/model_metrics.csv"    ${HDFS_BASE}/model_metrics/
hdfs dfs -put -f "$CSV_DIR/sample_prediction.csv" ${HDFS_BASE}/sample_prediction/

echo "HDFS upload done"



HIVE_HOST="hadoop-03.uni.innopolis.ru"

HIVE_PORT="10001"

HIVE_USER="team33"

PASSWORD_FILE="${HIVE_PASSWORD_FILE:-$HOME/bigdata-final-project/secrets/.psql.pass}"

HIVE_PASSWORD="$(head -n 1 "$PASSWORD_FILE")"

beeline -u "jdbc:hive2://${HIVE_HOST}:${HIVE_PORT}/" -n "${HIVE_USER}" -p "${HIVE_PASSWORD}" \
-e "CREATE DATABASE IF NOT EXISTS ml_stage3 LOCATION '/user/team33/project/hive/warehouse/mlstage3.db'; 

CREATE EXTERNAL TABLE IF NOT EXISTS ml_stage3.feature_columns (
  feature_type STRING,
  feature      STRING
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE
LOCATION '${HDFS_BASE}/feature_columns'
TBLPROPERTIES ('skip.header.line.count'='1');

CREATE EXTERNAL TABLE IF NOT EXISTS ml_stage3.dropped_columns (
  column_name STRING
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE
LOCATION '${HDFS_BASE}/dropped_columns'
TBLPROPERTIES ('skip.header.line.count'='1');

CREATE EXTERNAL TABLE IF NOT EXISTS ml_stage3.model_metrics (
  model                 STRING,
  accuracy              DOUBLE,
  f1                    DOUBLE,
  weighted_precision    DOUBLE,
  weighted_recall       DOUBLE,
  cv_best_params        STRING,
  cv_param_combinations INT,
  cv_folds              INT
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE
LOCATION '${HDFS_BASE}/model_metrics'
TBLPROPERTIES ('skip.header.line.count'='1');

CREATE EXTERNAL TABLE IF NOT EXISTS ml_stage3.sample_prediction (
  model            STRING,
  crash_record_id  STRING,
  actual_injury    STRING,
  predicted_injury STRING,
  prediction_index DOUBLE
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE
LOCATION '${HDFS_BASE}/sample_prediction'
TBLPROPERTIES ('skip.header.line.count'='1');

SHOW TABLES IN ml_stage3;"
