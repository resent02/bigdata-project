CREATE OR REPLACE VIEW v_count_crashes AS
SELECT COUNT(*) AS number_of_records FROM traffic_crashes_crashes;

CREATE OR REPLACE VIEW v_count_people AS
SELECT COUNT(*) AS number_of_records FROM traffic_crashes_people;

CREATE OR REPLACE VIEW v_count_vehicles AS
SELECT COUNT(*) AS number_of_records FROM traffic_crashes_vehicles;

CREATE OR REPLACE VIEW v_columns_crashes AS
SELECT column_name, data_type
FROM information_schema.columns
WHERE table_name = 'traffic_crashes_crashes'
ORDER BY ordinal_position;

CREATE OR REPLACE VIEW v_columns_people AS
SELECT column_name, data_type
FROM information_schema.columns
WHERE table_name = 'traffic_crashes_people'
ORDER BY ordinal_position;

CREATE OR REPLACE VIEW v_columns_vehicles AS
SELECT column_name, data_type
FROM information_schema.columns
WHERE table_name = 'traffic_crashes_vehicles'
ORDER BY ordinal_position;

CREATE OR REPLACE VIEW v_sample_crashes AS
SELECT * FROM traffic_crashes_crashes LIMIT 10;

CREATE OR REPLACE VIEW v_sample_people AS
SELECT * FROM traffic_crashes_people LIMIT 10;

CREATE OR REPLACE VIEW v_sample_vehicles AS
SELECT * FROM traffic_crashes_vehicles LIMIT 10;