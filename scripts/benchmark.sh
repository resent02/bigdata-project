#!/usr/bin/env bash
set -euo pipefail

./scripts/benchmark_sqoop_imports.sh
./scripts/run_spark_benchmark.sh

echo
echo "All benchmarks finished."
echo "Import results results/sqoop_import_results.csv"
echo "Spark results  results/spark_benchmark_results.csv"