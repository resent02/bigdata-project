""" benchmarking data types using spark queries"""
import argparse
import csv
import time

from pyspark.sql import SparkSession
from pyspark.sql.functions import col


def now_ms():
    """Return the current time in milliseconds."""
    return int(time.time() * 1000)


def benchmark_operation(name, func, repeats):
    """Benchmark a function and return timing statistics"""
    times = []
    error = ""

    for _ in range(repeats):
        start = now_ms()
        try:
            result = func()
            _ = result
            end = now_ms()
            times.append(end - start)
        except Exception as exception:  # pylint: disable=broad-except
            error = str(exception).replace("\n", " ").replace(",", ";")
            break

    if error:
        return {
            "operation": name,
            "avg_ms": "",
            "min_ms": "",
            "max_ms": "",
            "runs_ms": "|".join(str(x) for x in times),
            "status": "ERROR",
            "error": error,
        }

    measured = times[1:] if len(times) > 1 else times

    return {
        "operation": name,
        "avg_ms": round(sum(measured) / len(measured), 2),
        "min_ms": min(measured),
        "max_ms": max(measured),
        "runs_ms": "|".join(str(x) for x in times),
        "status": "OK",
        "error": "",
    }


def read_table(spark, fmt, path):
    """Read a Spark table from Avro or Parquet format."""
    if fmt == "avro":
        return spark.read.format("avro").load(path)
    if fmt == "parquet":
        return spark.read.parquet(path)
    raise ValueError(f"Unsupported format: {fmt}")


def main():  # pylint: disable=too-many-locals
    """Run Spark benchmarks and write the results to a CSV file."""
    parser = argparse.ArgumentParser()
    parser.add_argument("--base-hdfs-dir", required=True)
    parser.add_argument("--repeats", type=int, default=4)
    parser.add_argument("--output", required=True)
    args = parser.parse_args()

    spark = (
        SparkSession.builder
        .appName("FormatCompressionBenchmark")
        .config("spark.sql.shuffle.partitions", "8")
        .getOrCreate()
    )

    combos = [
        ("avro", "gzip"),
        ("avro", "snappy"),
        ("avro", "bzip2"),
        ("parquet", "gzip"),
        ("parquet", "snappy"),
    ]

    tables = [
        "traffic_crashes_crashes",
        "traffic_crashes_people",
        "traffic_crashes_vehicles",
    ]

    results = []

    for fmt, codec in combos:
        combo_name = f"{fmt}_{codec}"
        combo_base = f"{args.base_hdfs_dir}/{combo_name}"

        for table in tables:
            table_path = f"{combo_base}/{table}"
            print(f"Benchmarking {combo_name} -> {table_path}")

            try:
                data_frame = read_table(spark, fmt, table_path)
            except Exception as exception:  # pylint: disable=broad-except
                results.append({
                    "format": fmt,
                    "codec": codec,
                    "table": table,
                    "operation": "read_table",
                    "avg_ms": "",
                    "min_ms": "",
                    "max_ms": "",
                    "runs_ms": "",
                    "status": "ERROR",
                    "error": str(exception).replace("\n", " ").replace(",", ";"),
                })
                continue

            ops = []
            ops.append(
                benchmark_operation("full_count", data_frame.count, args.repeats)
            )

            if table == "traffic_crashes_crashes":
                ops.append(
                    benchmark_operation(
                        "filter_crash_month_eq_1",
                        lambda dataframe=data_frame: dataframe.filter(
                            col("crash_month") == 1
                        ).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_crash_month",
                        lambda dataframe=data_frame: dataframe.groupBy(
                            "crash_month"
                        ).count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_crash_date_limit_1000",
                        lambda dataframe=data_frame: dataframe.orderBy(
                            col("crash_date")
                        ).limit(1000).take(1000),
                        args.repeats
                    )
                )

            elif table == "traffic_crashes_people":
                ops.append(
                    benchmark_operation(
                        "filter_sex_eq_M",
                        lambda dataframe=data_frame: dataframe.filter(
                            col("sex") == "M"
                        ).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_sex",
                        lambda dataframe=data_frame: dataframe.groupBy(
                            "sex"
                        ).count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_age_limit_1000",
                        lambda dataframe=data_frame: dataframe.orderBy(
                            col("age")
                        ).limit(1000).take(1000),
                        args.repeats
                    )
                )

            elif table == "traffic_crashes_vehicles":
                ops.append(
                    benchmark_operation(
                        "filter_vehicle_year_ge_2015",
                        lambda dataframe=data_frame: dataframe.filter(
                            col("vehicle_year") >= 2015
                        ).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_unit_type",
                        lambda dataframe=data_frame: dataframe.groupBy(
                            "unit_type"
                        ).count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_vehicle_year_limit_1000",
                        lambda dataframe=data_frame: dataframe.orderBy(
                            col("vehicle_year")
                        ).limit(1000).take(1000),
                        args.repeats
                    )
                )

            for operation in ops:
                results.append({
                    "format": fmt,
                    "codec": codec,
                    "table": table,
                    "operation": operation["operation"],
                    "avg_ms": operation["avg_ms"],
                    "min_ms": operation["min_ms"],
                    "max_ms": operation["max_ms"],
                    "runs_ms": operation["runs_ms"],
                    "status": operation["status"],
                    "error": operation["error"],
                })

    with open(args.output, "w", newline="", encoding="utf-8") as output_file:
        writer = csv.DictWriter(
            output_file,
            fieldnames=[
                "format", "codec", "table", "operation",
                "avg_ms", "min_ms", "max_ms", "runs_ms",
                "status", "error"
            ]
        )
        writer.writeheader()
        writer.writerows(results)

    spark.stop()


if __name__ == "__main__":
    main()
