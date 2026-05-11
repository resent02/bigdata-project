#!/usr/bin/env bash
set -euo pipefail

DB_HOST="hadoop-04.uni.innopolis.ru"
DB_NAME="team33_projectdb"
DB_USER="team33"
WAREHOUSE_DIR="project/warehouse"

if [[ -z "${password:-}" ]]; then
  if [[ -f "secrets/.psql.pass" ]]; then
    password="$(< secrets/.psql.pass)"
  else
    echo "ERROR: set \$password or create secrets/.psql.pass"
    exit 1
  fi
fi

HDFS_DEFAULT_FS="$(hdfs getconf -confKey fs.defaultFS)"
HDFS_WAREHOUSE_PATH="${HDFS_DEFAULT_FS}/user/${DB_USER}/${WAREHOUSE_DIR}"

echo "Using HDFS warehouse path: ${HDFS_WAREHOUSE_PATH}"

if hdfs dfs -test -e "${HDFS_WAREHOUSE_PATH}"; then
  echo "Deleting existing HDFS directory: ${HDFS_WAREHOUSE_PATH}"
  hdfs dfs -rm -r -f "${HDFS_WAREHOUSE_PATH}"
fi

sqoop import-all-tables \
  --connect "jdbc:postgresql://${DB_HOST}/${DB_NAME}" \
  --username "${DB_USER}" \
  --password "${password}" \
  --as-parquetfile \
  --compress \
  --compression-codec=snappy \
  --warehouse-dir "${WAREHOUSE_DIR}" \
  -m 1