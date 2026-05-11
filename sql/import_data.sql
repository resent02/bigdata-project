START TRANSACTION;

-- always test if you can import the data from PgAdmin then you automate it by writing the script

COPY traffic_crashes_crashes FROM STDIN WITH CSV HEADER DELIMITER ',' NULL AS '';

COPY traffic_crashes_vehicles FROM STDIN WITH CSV HEADER DELIMITER ',' NULL AS '';

COPY traffic_crashes_people FROM STDIN WITH CSV HEADER DELIMITER ',' NULL AS '';

COMMIT;