create database perf;
use perf;

-- Table with many non-indexed key columns
CREATE TABLE costly_table (
    id BIGINT PRIMARY KEY,
    column_a VARCHAR(255),
    column_b VARCHAR(255),
    column_c TEXT, -- Large TEXT column
    column_d DOUBLE,
    column_e BOOLEAN,
    column_f VARCHAR(255),
    column_g VARCHAR(255),
    column_h TEXT, -- Another large TEXT column
    column_i INTEGER,
    column_j DATE,
    column_k VARCHAR(255),
    column_l VARCHAR(255),
    column_m TEXT,
    column_n DOUBLE,
    column_o BOOLEAN,
    column_p VARCHAR(255),
    column_q VARCHAR(255),
    column_r TEXT,
    column_s INTEGER,
    column_t DATE,
    column_u VARCHAR(255),
    column_v VARCHAR(255),
    column_w TEXT,
    column_x DOUBLE,
    column_y BOOLEAN,
    column_z VARCHAR(255)
);

-- No indexes on columns that would likely be used in searches
-- (other than the primary key)

-- Relationship with another table without indexes on the join keys
CREATE TABLE another_costly_table (
    another_id BIGINT PRIMARY KEY,
    fk_costly_table BIGINT,
    value VARCHAR(100)
    -- No index on fk_costly_table
);

-- Quick way to insert 1000 rows into costly_table using a stored procedure
DELIMITER //
CREATE PROCEDURE insert_costly_data(IN num_rows INT)
BEGIN
    DECLARE i INT DEFAULT 1;
    WHILE i <= num_rows DO
        INSERT INTO costly_table (
            id, column_a, column_b, column_c, column_d, column_e, column_f, column_g, column_h, column_i, column_j,
            column_k, column_l, column_m, column_n, column_o, column_p, column_q, column_r, column_s, column_t,
            column_u, column_v, column_w, column_x, column_y, column_z
        )
        VALUES (
            i,
            CONCAT('Value A ', i),
            CONCAT('Value B ', i),
            REPEAT('This is a long text value to make the row bigger. ', 100),
            RAND() * 1000,
            IF(RAND() > 0.5, TRUE, FALSE),
            CONCAT('Value F ', i),
            CONCAT('Value G ', i),
            REPEAT('Another lengthy text for demonstration purposes. ', 150),
            FLOOR(RAND() * 100),
            CURDATE() - INTERVAL FLOOR(RAND() * 365) DAY,
            CONCAT('Value K ', i),
            CONCAT('Value L ', i),
            REPEAT('More text to increase row size. ', 80),
            RAND() * 500,
            IF(RAND() > 0.5, TRUE, FALSE),
            CONCAT('Value P ', i),
            CONCAT('Value Q ', i),
            REPEAT('Even more text to make things slower. ', 120),
            FLOOR(RAND() * 50),
            CURDATE() - INTERVAL FLOOR(RAND() * 180) DAY,
            CONCAT('Value U ', i),
            CONCAT('Value V ', i),
            REPEAT('This is the final large text column for each row. ', 200),
            RAND() * 2000,
            IF(RAND() > 0.5, TRUE, FALSE),
            CONCAT('Value Z ', i)
        );
        SET i = i + 1;
    END WHILE;
END //
DELIMITER ;

-- Call the stored procedure to insert 1000 rows
CALL insert_costly_data(1000);

-- Quick way to insert some rows into another_costly_table
INSERT INTO another_costly_table (another_id, fk_costly_table, value) VALUES
(1, 1, 'Related Value 1'),
(2, 50, 'Related Value 50'),
(3, 100, 'Related Value 100'),
(4, 150, 'Related Value 150'),
(5, 200, 'Related Value 200');

-- Example of a costly query
SELECT ct.*, act.value
FROM costly_table ct
JOIN another_costly_table act ON ct.id = act.fk_costly_table
WHERE ct.column_b LIKE '%Value B%'
ORDER BY ct.column_f;

DELIMITER //
CREATE PROCEDURE insert_more_another_costly_data(IN start_id INT, IN num_rows INT, IN max_fk INT)
BEGIN
    DECLARE i INT DEFAULT 1;
    DECLARE current_id INT DEFAULT start_id;
    WHILE i <= num_rows DO
        INSERT INTO another_costly_table (another_id, fk_costly_table, value)
        VALUES (current_id, FLOOR(RAND() * max_fk) + 1, CONCAT('Related Value ', current_id));
        SET i = i + 1;
        SET current_id = current_id + 1;
    END WHILE;
END //
DELIMITER ;

-- Call the stored procedure to insert 995 more rows, starting from ID 6,
-- with fk_costly_table values between 1 and 1000 (adjust max_fk if needed)
CALL insert_more_another_costly_data(6, 995, 1000);

-- Verify the number of rows in another_costly_table
SELECT COUNT(*) FROM another_costly_table;