"""Module for creating PostgreSQL views for Data Description section in Superset Dashboard"""

import os
import psycopg2 as psql

BASE_DIR = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))
FILENAME = "create_the_data_description_stage_4.sql"

password_file = os.path.join(BASE_DIR, "secrets", ".psql.pass")
with open(password_file, "r", encoding="utf-8") as f:
    password = f.read().rstrip()

CONN_STRING = (
    "host=hadoop-04.uni.innopolis.ru "
    "port=5432 "
    "user=team33 "
    "dbname=team33_projectdb "
    f"password={password}"
)

with psql.connect(CONN_STRING) as conn:
    cur = conn.cursor()
    sql_file = os.path.join(BASE_DIR, "scripts", FILENAME)
    with open(sql_file, "r", encoding="utf-8") as f:
        cur.execute(f.read())

    conn.commit()
    print("Views created successfully.")
