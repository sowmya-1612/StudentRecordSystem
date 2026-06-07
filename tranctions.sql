USE student_db;

-- A transaction: enroll student AND add grade in one atomic operation
-- If either INSERT fails, BOTH are rolled back (undone)

START TRANSACTION;

INSERT INTO grades (student_id, course_id, marks, grade)
VALUES (2, 2, 81.0, 'A');

INSERT INTO attendance (student_id, date, status)
VALUES (2, '2024-01-17', 'PRESENT');

COMMIT;   -- saves both inserts permanently

-- To undo instead of saving, replace COMMIT with:
-- ROLLBACK;