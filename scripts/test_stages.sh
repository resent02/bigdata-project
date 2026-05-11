#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"

PASSWORD_FILE="${HIVE_PASSWORD_FILE:-$ROOT_DIR/secrets/.psql.pass}"
PASSWORD="$(head -n 1 "$PASSWORD_FILE")"

DB_HOST="hadoop-04.uni.innopolis.ru"
DB_USER="team33"
DB_NAME="team33_projectdb"

HIVE_URL="jdbc:hive2://hadoop-03.uni.innopolis.ru:10001"
BEELINE=(beeline -u "$HIVE_URL" -n "$DB_USER" -p "$PASSWORD")

PASS=0
FAIL=0

ok()   { echo "[PASS] $1"; PASS=$((PASS + 1)); }
fail() { echo "[FAIL] $1"; FAIL=$((FAIL + 1)); }

check_hdfs() {
    local path="$1"
    if hdfs dfs -test -e "$path" 2>/dev/null; then
        ok "HDFS: $path"
    else
        fail "HDFS missing: $path"
    fi
}

check_local_file() {
    local f="$1"
    if [[ -s "$f" ]]; then
        ok "file: $f"
    else
        fail "file missing or empty: $f"
    fi
}

PY="$ROOT_DIR/.venv/bin/python"

pg_query() {
    "$PY" - "$DB_HOST" "$DB_USER" "$DB_NAME" "$PASSWORD" "$1" 2>/dev/null <<'EOF' || true
import sys
import psycopg2
host, user, dbname, password, query = sys.argv[1:]
try:
    conn = psycopg2.connect(host=host, user=user, dbname=dbname,
                            password=password, connect_timeout=5)
    cur = conn.cursor()
    cur.execute(query)
    print(cur.fetchone()[0])
    conn.close()
except Exception:
    print(0)
EOF
}

check_pg_table() {
    local tbl="$1"
    local count
    count=$(pg_query "SELECT COUNT(*) FROM information_schema.tables \
        WHERE table_schema='public' AND table_name='$tbl';")
    if [[ "$count" == "1" ]]; then
        ok "pg table: $tbl"
    else
        fail "pg table missing: $tbl"
    fi
}

check_pg_view() {
    local v="$1"
    local count
    count=$(pg_query "SELECT COUNT(*) FROM information_schema.views \
        WHERE table_schema='public' AND table_name='$v';")
    if [[ "$count" == "1" ]]; then
        ok "pg view: $v"
    else
        fail "pg view missing: $v"
    fi
}

check_hive_table() {
    local db="$1"
    local tbl="$2"
    local found
    found=$("${BEELINE[@]}" -e "SHOW TABLES IN $db LIKE '$tbl';" 2>/dev/null \
        | grep -c "$tbl" || true)
    if [[ "$found" -ge 1 ]]; then
        ok "hive table: $db.$tbl"
    else
        fail "hive table missing: $db.$tbl"
    fi
}

run_pylint() {
    local script="$1"
    pylint "$ROOT_DIR/$script" --fail-under=7.0 \
        && ok "pylint: $script" \
        || fail "pylint: $script (score < 7.0)"
}

echo "Stage 1 - PostgreSQL tables exist after data ingestion"
for tbl in traffic_crashes_crashes traffic_crashes_vehicles traffic_crashes_people; do
    check_pg_table "$tbl"
done

echo "Stage 1 - HDFS directories exist after Sqoop import"
for tbl in traffic_crashes_crashes traffic_crashes_vehicles traffic_crashes_people; do
    check_hdfs "project/warehouse/$tbl"
done

echo "Stage 2 - Hive tables exist in team33_projectdb"
for tbl in crashes_opt q1_results q2_results q3_results q4_results q5_results; do
    check_hive_table "team33_projectdb" "$tbl"
done

echo "Stage 2 - HQL output files exist after beeline queries"
for f in \
    output/hive_results.txt \
    output/optimized_results.txt \
    output/q1.txt output/q2.txt output/q3.txt output/q4.txt output/q5.txt; do
    check_local_file "$ROOT_DIR/$f"
done

echo "Stage 2 - CSV exports exist after hdfs cat"
for f in \
    output/q1.csv output/q2.csv output/q3.csv output/q4.csv output/q5.csv; do
    check_local_file "$ROOT_DIR/$f"
done

echo "Stage 3 - HDFS ML artifacts exist after spark-submit"
for path in \
    /user/team33/project/models/model1 \
    /user/team33/project/models/model2 \
    /user/team33/project/output/model1_predictions \
    /user/team33/project/output/model2_predictions \
    /user/team33/project/output/evaluation; do
    check_hdfs "$path"
done

echo "Stage 3 - local ML output files exist after hdfs getmerge"
for f in \
    output/model1_predictions.csv \
    output/model2_predictions.csv \
    output/evaluation.csv \
    data/train.json \
    data/test.json; do
    check_local_file "$ROOT_DIR/$f"
done

echo "Stage 3 - local ML CSV files exist before HDFS upload in prepare_stage3_to_hive"
for f in \
    output/ml/feature_columns.csv \
    output/ml/dropped_columns.csv \
    output/ml/model_metrics.csv \
    output/ml/sample_prediction.csv; do
    check_local_file "$ROOT_DIR/$f"
done

echo "Stage 4 - Hive tables exist in ml_stage3 after prepare_stage3_to_hive"
for tbl in feature_columns dropped_columns model_metrics sample_prediction; do
    check_hive_table "ml_stage3" "$tbl"
done

echo "Stage 4 - PostgreSQL views exist after Superset data description setup"
for v in \
    v_count_crashes v_count_people v_count_vehicles \
    v_columns_crashes v_columns_people v_columns_vehicles \
    v_sample_crashes v_sample_people v_sample_vehicles; do
    check_pg_view "$v"
done

echo "Pylint - checking Python scripts score"
run_pylint "scripts/build_projectdb.py"
run_pylint "scripts/ml_pipeline.py"
run_pylint "scripts/create_the_data_description_views.py"
run_pylint "scripts/spark_benchmark.py"

echo "Results: $PASS passed, $FAIL failed"

if [[ "$FAIL" -gt 0 ]]; then
    exit 1
fi
