#!/usr/bin/env bash
set -euo pipefail

RESULTS_DIR="results"
mkdir -p "${RESULTS_DIR}"

HDFS_DEFAULT_FS="$(hdfs getconf -confKey fs.defaultFS)"
BASE_HDFS_DIR="${HDFS_DEFAULT_FS}/user/team33/project/benchmarks"
OUTPUT_CSV="${RESULTS_DIR}/spark_benchmark_results.csv"

spark-submit \
  --packages org.apache.spark:spark-avro_2.12:3.2.4 \
  scripts/spark_benchmark.py \
  --base-hdfs-dir "${BASE_HDFS_DIR}" \
  --repeats 4 \
  --output "${OUTPUT_CSV}"

echo "Using HDFS path: ${BASE_HDFS_DIR}"
echo "Saved Spark benchmark results to ${OUTPUT_CSV}"