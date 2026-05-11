#!/bin/bash

url="https://disk.yandex.ru/d/32MyeIXwIFxmYA"

echo "Downloading dataset from YandexDisk"
wget "$(yadisk-direct $url)" -O ~/bigdata-final-project/data/data.zip

cd ~/bigdata-final-project/data
echo "Unzipping Dataset Archive"
unzip -o data.zip -d ~/bigdata-final-project/data

echo "Deleting Archive"
rm ~/bigdata-final-project/data/data.zip
