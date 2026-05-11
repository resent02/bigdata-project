START TRANSACTION;

--checking the content of tables
SELECT * FROM traffic_crashes_crashes LIMIT 1;
SELECT * FROM traffic_crashes_vehicles LIMIT 1;
SELECT * FROM traffic_crashes_people LIMIT 1;

SELECT COUNT(*) FROM traffic_crashes_crashes;
SELECT COUNT(*) FROM traffic_crashes_vehicles;
SELECT COUNT(*) FROM traffic_crashes_people;

COMMIT;