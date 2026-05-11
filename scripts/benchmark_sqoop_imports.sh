#!/usr/bin/env bash
set -euo pipefail

DB_HOST="hadoop-04.uni.innopolis.ru"
DB_NAME="team33_projectdb"
DB_USER="team33"

if [[ -z "${password:-}" ]]; then
  if [[ -f "secrets/.psql.pass" ]]; then
    password="$(< secrets/.psql.pass)"
  else
    echo "ERROR: set \$password or create secrets/.psql.pass"
    exit 1
  fi
fi

JDBC_URL="jdbc:postgresql://${DB_HOST}/${DB_NAME}"
BASE_HDFS_DIR="/user/${DB_USER}/project/benchmarks"
LOCAL_RESULTS_DIR="results"
mkdir -p "${LOCAL_RESULTS_DIR}"

MAPPERS=1

# Valid benchmark combinations only
COMBOS=(
  "avro gzip"
  "avro snappy"
  "avro bzip2"
  "parquet gzip"
  "parquet snappy"
)

format_flag() {
  case "$1" in
    avro) echo "--as-avrodatafile" ;;
    parquet) echo "--as-parquetfile" ;;
    *)
      echo "Unknown format: $1" >&2
      exit 1
      ;;
  esac
}

codec_args() {
  case "$1" in
    gzip)
      # Sqoop default compression (deflate/gzip)
      echo "--compress"
      ;;
    snappy)
      echo "--compress --compression-codec=snappy"
      ;;
    bzip2)
      echo "--compress --compression-codec=bzip2"
      ;;
    *)
      echo "Unknown codec: $1" >&2
      exit 1
      ;;
  esac
}

now_ms() {
  date +%s%3N
}

CSV_FILE="${LOCAL_RESULTS_DIR}/sqoop_import_results.csv"
echo "format,codec,import_ms,hdfs_bytes,hdfs_dir" > "${CSV_FILE}"

echo "Starting Sqoop import benchmark..."
echo

for combo in "${COMBOS[@]}"; do
  fmt="$(echo "${combo}" | awk '{print $1}')"
  codec="$(echo "${combo}" | awk '{print $2}')"

  BENCH_NAME="${fmt}_${codec}"
  HDFS_DIR="${BASE_HDFS_DIR}/${BENCH_NAME}"
  WAREHOUSE_DIR="project/benchmarks/${BENCH_NAME}"

  
  echo "Import benchmark: ${BENCH_NAME}"
  echo "HDFS dir: ${HDFS_DIR}"
  

  if hdfs dfs -test -e "${HDFS_DIR}"; then
    echo "Deleting existing HDFS directory: ${HDFS_DIR}"
    hdfs dfs -rm -r -f "${HDFS_DIR}"
  fi

  IMPORT_START=$(now_ms)

  sqoop import-all-tables \
    --connect "${JDBC_URL}" \
    --username "${DB_USER}" \
    --password "${password}" \
    $(codec_args "${codec}") \
    $(format_flag "${fmt}") \
    --warehouse-dir "${WAREHOUSE_DIR}" \
    -m "${MAPPERS}"

  IMPORT_END=$(now_ms)
  IMPORT_MS=$((IMPORT_END - IMPORT_START))

  HDFS_BYTES=$(hdfs dfs -du -s "${HDFS_DIR}" | awk '{print $1}')

  echo "${fmt},${codec},${IMPORT_MS},${HDFS_BYTES},${HDFS_DIR}" >> "${CSV_FILE}"

  echo "Import time: ${IMPORT_MS} ms"
  echo "HDFS size:   ${HDFS_BYTES} bytes"
  echo
done

echo "Done."
echo "Saved: ${CSV_FILE}"