-- 10 sample students (ids assigned 1–10 by H2 identity)
INSERT INTO students (name, email, major) VALUES
('Alice Johnson', 'alice.johnson@campus.edu', 'Computer Science'),
('Ben Carter', 'ben.carter@campus.edu', 'Electronics'),
('Chloe Rivera', 'chloe.rivera@campus.edu', 'Mechanical Engineering'),
('David Kim', 'david.kim@campus.edu', 'Computer Science'),
('Elena Patel', 'elena.patel@campus.edu', 'Economics'),
('Farid Nassar', 'farid.nassar@campus.edu', 'Physics'),
('Gina Owens', 'gina.owens@campus.edu', 'Economics'),
('Hugo Blake', 'hugo.blake@campus.edu', 'Electronics'),
('Irene Cho', 'irene.cho@campus.edu', 'Mechanical Engineering'),
('Jack Malik', 'jack.malik@campus.edu', 'Physics');

-- 10 sample courses
INSERT INTO courses (code, title, credits) VALUES
('BITS-F311', 'Computer Networks', 3),
('BITS-F312', 'Microprocessors', 3),
('BITS-F313', 'Thermodynamics', 3),
('BITS-F431', 'Database Systems', 4),
('BITS-F432', 'Operating Systems', 4),
('BITS-F441', 'Artificial Intelligence', 4),
('BITS-F463', 'Data Mining', 3),
('ECON-F211', 'Microeconomics', 3),
('PHY-F341', 'Electromagnetism', 4),
('MATH-F211', 'Mathematical Logic', 2);

-- Enrollments (inner join view); unique (student_id, course_id)
INSERT INTO enrollments (student_id, course_id, grade) VALUES
(1, 1, 'A'), (1, 4, 'A-'), (2, 2, 'B+'), (2, 9, 'B'),
(3, 3, 'A'), (3, 9, 'A-'), (4, 1, 'B+'), (4, 5, 'A'),
(5, 8, 'B'), (5, 10, 'A-'), (6, 9, 'A'), (6, 10, 'B+'),
(7, 8, 'A-'), (7, 7, 'B'), (8, 2, 'A'), (8, 6, 'B+'),
(9, 3, 'B+'), (9, 4, 'A-'), (10, 5, 'B'), (10, 6, 'A');
