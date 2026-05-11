#!/bin/bash

VENV_DIR=".venv"

if [ ! -d "$VENV_DIR" ]; then
    echo "Creating virtual environment in $VENV_DIR..."
    python3.11 -m venv "$VENV_DIR"
    if [ $? -ne 0 ]; then
        echo "Failed to create venv. Ensure python3.11-venv is installed."
        return 1 2>/dev/null || exit 1
    fi
else
    echo "Virtual environment already exists."
fi

source .venv/bin/activate
pip install psycopg2-binary

echo "Running build_projectdb.py"

python scripts/build_projectdb.py

