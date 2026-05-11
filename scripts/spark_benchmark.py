import argparse
import csv
import time
from pyspark.sql import SparkSession
from pyspark.sql.functions import col


def now_ms():
    return int(time.time() * 1000)


def benchmark_operation(name, func, repeats):
    times = []
    error = ""

    for _ in range(repeats):
        start = now_ms()
        try:
            result = func()
            _ = result
            end = now_ms()
            times.append(end - start)
        except Exception as e:
            error = str(e).replace("\n", " ").replace(",", ";")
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
    if fmt == "avro":
        return spark.read.format("avro").load(path)
    if fmt == "parquet":
        return spark.read.parquet(path)
    raise ValueError(f"Unsupported format: {fmt}")


def main():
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
                df = read_table(spark, fmt, table_path)
            except Exception as e:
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
                    "error": str(e).replace("\n", " ").replace(",", ";"),
                })
                continue

            ops = []
            ops.append(
                benchmark_operation("full_count", lambda: df.count(), args.repeats)
            )

            if table == "traffic_crashes_crashes":
                ops.append(
                    benchmark_operation(
                        "filter_crash_month_eq_1",
                        lambda: df.filter(col("crash_month") == 1).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_crash_month",
                        lambda: df.groupBy("crash_month").count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_crash_date_limit_1000",
                        lambda: df.orderBy(col("crash_date")).limit(1000).take(1000),
                        args.repeats
                    )
                )

            elif table == "traffic_crashes_people":
                ops.append(
                    benchmark_operation(
                        "filter_sex_eq_M",
                        lambda: df.filter(col("sex") == "M").count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_sex",
                        lambda: df.groupBy("sex").count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_age_limit_1000",
                        lambda: df.orderBy(col("age")).limit(1000).take(1000),
                        args.repeats
                    )
                )

            elif table == "traffic_crashes_vehicles":
                ops.append(
                    benchmark_operation(
                        "filter_vehicle_year_ge_2015",
                        lambda: df.filter(col("vehicle_year") >= 2015).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "group_by_unit_type",
                        lambda: df.groupBy("unit_type").count().limit(100).count(),
                        args.repeats
                    )
                )
                ops.append(
                    benchmark_operation(
                        "sort_by_vehicle_year_limit_1000",
                        lambda: df.orderBy(col("vehicle_year")).limit(1000).take(1000),
                        args.repeats
                    )
                )

            for op in ops:
                results.append({
                    "format": fmt,
                    "codec": codec,
                    "table": table,
                    "operation": op["operation"],
                    "avg_ms": op["avg_ms"],
                    "min_ms": op["min_ms"],
                    "max_ms": op["max_ms"],
                    "runs_ms": op["runs_ms"],
                    "status": op["status"],
                    "error": op["error"],
                })

    with open(args.output, "w", newline="") as f:
        writer = csv.DictWriter(
            f,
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