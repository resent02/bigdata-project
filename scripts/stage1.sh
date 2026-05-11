#!/bin/bash

echo "Data collection Started"
bash scripts/data_collection.sh
echo "Data collection Finished"


echo "Creating Tabls And Ingesting Data to PostgreSQL"
bash scripts/data_storage.sh
echo "Ingestion Finished"

echo "Ingestion using Sqoop to HDFS"
bash scripts/ingest_sqoop.sh
echo "Sqoop Ingestion Finished"