""" Filling database using psycopg2 driver"""
import os
from pprint import pprint

import psycopg2 as psql


BASE_DIR = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))


def read_password():
    """Read the PostgreSQL password from the secrets file"""
    password_file = os.path.join(BASE_DIR, "secrets", ".psql.pass")

    with open(password_file, "r", encoding="utf-8") as file:
        return file.read().rstrip()


def build_connection_string(password):
    """Build the PostgreSQL connection string"""
    return (
        "host=hadoop-04.uni.innopolis.ru "
        "port=5432 "
        "user=team33 "
        "dbname=team33_projectdb "
        f"password={password}"
    )


def read_copy_commands():
    """Read COPY commands from import_data.sql"""
    import_data_path = os.path.join(BASE_DIR, "sql", "import_data.sql")

    with open(import_data_path, "r", encoding="utf-8") as file:
        return [
            line.strip()
            for line in file.readlines()
            if line.strip().upper().startswith("COPY ")
        ]


def execute_sql_file(cursor, file_path):
    """Execute all SQL content from a file"""
    with open(file_path, "r", encoding="utf-8") as file:
        cursor.execute(file.read())


def import_csv_data(cursor, copy_command, csv_path):
    """Import CSV data using PostgreSQL COPY"""
    with open(csv_path, "r", encoding="utf-8") as csv_file:
        cursor.copy_expert(copy_command, csv_file)


def run_test_queries(cursor):
    """Run SELECT queries from test_database.sql and print their results"""
    test_sql_path = os.path.join(BASE_DIR, "sql", "test_database.sql")

    with open(test_sql_path, "r", encoding="utf-8") as file:
        sql = file.read()

    for command in sql.split(";"):
        command = command.strip()

        if not command:
            continue

        if command.upper().startswith("SELECT"):
            cursor.execute(command)
            print(command)
            pprint(cursor.fetchall())


def main():
    """Create tables, import CSV data, and run database tests"""
    password = read_password()
    conn_string = build_connection_string(password)

    create_tables_path = os.path.join(BASE_DIR, "sql", "create_tables.sql")

    csv_files = [
        os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_Crashes.csv"),
        os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_Vehicles.csv"),
        os.path.join(BASE_DIR, "data", "Traffic_Crashes_-_People.csv"),
    ]

    copy_commands = read_copy_commands()

    with psql.connect(conn_string) as connection:
        cursor = connection.cursor()

        execute_sql_file(cursor, create_tables_path)
        connection.commit()

        for copy_command, csv_path in zip(copy_commands, csv_files):
            import_csv_data(cursor, copy_command, csv_path)

        connection.commit()

        pprint(connection)
        run_test_queries(cursor)


if __name__ == "__main__":
    main()
