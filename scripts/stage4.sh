#!/bin/bash

source .venv/bin/activate

echo "Creating PostgreSQL views for Superset data description..."

python scripts/create_the_data_description_views.py

echo "Done."

echo "Preparing ML results to HIVE."

bash scripts/prepare_stage3_to_hive.sh

echo "Done."