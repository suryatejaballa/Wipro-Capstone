-- Exercise 3: Sample SQL Queries (Verified against studentdb schema)

-- 1. All students ordered by marks descending
SELECT student_id, student_name, department, marks
FROM students
ORDER BY marks DESC;

-- 2. Department-wise student count and average marks
SELECT department, COUNT(*) AS student_count, ROUND(AVG(marks), 2) AS avg_marks
FROM students
GROUP BY department
ORDER BY avg_marks DESC;

-- 3. Top scorers scoring above 90
SELECT student_name, department, marks
FROM students
WHERE marks > 90
ORDER BY marks DESC;

-- 4. Highest scoring student per department (window function - MySQL 8 / H2 2.2)
SELECT department, student_name, marks
FROM (
    SELECT department, student_name, marks,
           ROW_NUMBER() OVER (PARTITION BY department ORDER BY marks DESC) AS rn
    FROM students
) ranked
WHERE rn = 1;

-- 5. Grade classification using CASE expression
SELECT student_name, marks,
       CASE
           WHEN marks >= 90 THEN 'A+'
           WHEN marks >= 80 THEN 'A'
           WHEN marks >= 70 THEN 'B+'
           ELSE 'B'
       END AS grade
FROM students
ORDER BY student_id;
