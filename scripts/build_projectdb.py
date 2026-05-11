import os
from pprint import pprint
import psycopg2 as psql


BASE_DIR = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))

# Read password
password_file = os.path.join(BASE_DIR, "secrets", ".psql.pass")
with open(password_file, "r") as f:
    password = f.read().rstrip()

# Build connection string
conn_string = (
    "host=hadoop-04.uni.innopolis.ru "
    "port=5432 "
    "user=team33 "
    "dbname=team33_projectdb "
    "password={}".format(password)
)

# Connect to the remote dbms
with psql.connect(conn_string) as conn:
    cur = conn.cursor()

    # Execute create_tables.sql
    with open(os.path.join(BASE_DIR, "sql", "create_tables.sql"), "r") as f:
        content = f.read()
        cur.execute(content)
    conn.commit()

    # read COPY commands from import_data.sql
    with open(os.path.join(BASE_DIR, "sql", "import_data.sql"), "r") as f:
        commands = [
            line.strip()
            for line in f.readlines()
            if line.strip().upper().startswith("COPY ")
        ]

    # Import crashes
    with open(os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_Crashes.csv"), "r") as crashes_file:
        cur.copy_expert(commands[0], crashes_file)

    # Import vehicles
    with open(os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_Vehicles.csv"), "r") as vehicles_file:
        cur.copy_expert(commands[1], vehicles_file)

    # Import people
    with open(os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_People.csv"), "r") as people_file:
        cur.copy_expert(commands[2], people_file)

    conn.commit()

    pprint(conn)

    with open(os.path.join(BASE_DIR, "sql", "test_database.sql"), "r") as f:
        sql = f.read()

    for command in sql.split(";"):
        command = command.strip()
        if not command:
            continue
        if command.upper().startswith("SELECT"):
            cur.execute(command)
            print(command)
            pprint(cur.fetchall())