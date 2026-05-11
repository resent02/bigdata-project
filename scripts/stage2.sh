#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
OUT_DIR="$ROOT_DIR/output"

SQL_DIR="$ROOT_DIR/sql"

PASSWORD_FILE="${HIVE_PASSWORD_FILE:-$ROOT_DIR/secrets/.psql.pass}"

PASSWORD="$(head -n 1 "$PASSWORD_FILE")"
BEELINE=(beeline -u jdbc:hive2://hadoop-03.uni.innopolis.ru:10001 -n team33 -p "$PASSWORD")

log() {
  printf '[stage2] %s\n' "$1"
}

run_hql() {
  local hql="$1"
  local log="$2"
  log "Running $(basename "$hql")"
  "${BEELINE[@]}" -f "$hql" >"$log" 2>&1
}

export_csv() {
  local name="$1"
  local header="$2"
  log "Exporting $name.csv"
  printf '%s\n' "$header" >"$OUT_DIR/$name.csv"
  hdfs dfs -cat "project/output/$name"/* >>"$OUT_DIR/$name.csv"
}

log "Using SQL dir: $SQL_DIR"
log "Writing output to: $OUT_DIR"
mkdir -p "$OUT_DIR"

run_hql "$SQL_DIR/db.hql" "$OUT_DIR/hive_results.txt"
run_hql "$SQL_DIR/optimized.hql" "$OUT_DIR/optimized_results.txt"

run_hql "$SQL_DIR/q1.hql" "$OUT_DIR/q1.txt"
export_csv q1 "most_severe_injury,cnt"

run_hql "$SQL_DIR/q2.hql" "$OUT_DIR/q2.txt"
export_csv q2 "crash_hour,cnt"

run_hql "$SQL_DIR/q3.hql" "$OUT_DIR/q3.txt"
export_csv q3 "weather_condition,most_severe_injury,cnt"

run_hql "$SQL_DIR/q4.hql" "$OUT_DIR/q4.txt"
export_csv q4 "lighting_condition,most_severe_injury,cnt"

run_hql "$SQL_DIR/q5.hql" "$OUT_DIR/q5.txt"
export_csv q5 "lat_bin,lon_bin,severity_score"
