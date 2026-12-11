\set ON_ERROR_STOP on
\encoding UTF8
\pset pager off

BEGIN;
SET LOCAL search_path TO public;

-- Run only against the newly created, empty LMS database.
DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM teacher)
        OR EXISTS (SELECT 1 FROM student)
        OR EXISTS (SELECT 1 FROM study_groups)
        OR EXISTS (SELECT 1 FROM course)
        OR EXISTS (SELECT 1 FROM schedule)
        OR EXISTS (SELECT 1 FROM student_group)
        OR EXISTS (SELECT 1 FROM course_group) THEN
        RAISE EXCEPTION 'LMS seed requires empty tables. No data has been changed.';
    END IF;
END $$;

-- 1. Teachers (teacher 6 has no courses, teacher 1 has two).
INSERT INTO teacher (id, first_name, last_name) VALUES
    (1, 'Дмитрий', 'Соколов'),
    (2, 'Анна', 'Волкова'),
    (3, 'Сергей', 'Михайлов'),
    (4, 'Ольга', 'Новикова'),
    (5, 'Андрей', 'Павлов'),
    (6, 'Елена', 'Смирнова');

-- 2. Groups.
INSERT INTO study_groups (id, name) VALUES
    (1, 'Java-101'),
    (2, 'Java-102'),
    (3, 'Backend-201'),
    (4, 'Backend-202');

-- 3. Courses.
INSERT INTO course (id, name, description, teacher_id) VALUES
    (1, 'Java Core', 'Основы Java, ООП, коллекции и исключения', 1),
    (2, 'Spring Boot', 'Разработка серверных приложений на Spring Boot', 2),
    (3, 'PostgreSQL', 'SQL, проектирование схем, индексы и транзакции', 3),
    (4, 'REST API', 'Проектирование HTTP API, DTO и обработка ошибок', 4),
    (5, 'Git и Maven', 'Контроль версий, сборка и управление зависимостями', 1),
    (6, 'Микросервисная архитектура', 'Взаимодействие сервисов и основы распределённых систем', 5);

-- 4. Students.
INSERT INTO student (id, first_name, last_name) VALUES
    (1, 'Александр', 'Воробьёв'),
    (2, 'Екатерина', 'Морозова'),
    (3, 'Михаил', 'Кузнецов'),
    (4, 'Анастасия', 'Лебедева'),
    (5, 'Артём', 'Фёдоров'),
    (6, 'Виктория', 'Орлова'),
    (7, 'Илья', 'Никитин'),
    (8, 'Мария', 'Козлова'),
    (9, 'Даниил', 'Петров'),
    (10, 'Полина', 'Семенова'),
    (11, 'Максим', 'Васильев'),
    (12, 'Софья', 'Попова'),
    (13, 'Никита', 'Зайцев'),
    (14, 'Дарья', 'Белова'),
    (15, 'Кирилл', 'Алексеев'),
    (16, 'Алина', 'Григорьева'),
    (17, 'Роман', 'Макаров'),
    (18, 'Валерия', 'Степанова'),
    (19, 'Тимур', 'Ахметов'),
    (20, 'Аделина', 'Юсупова'),
    (21, 'Егор', 'Беляев'),
    (22, 'Ксения', 'Филиппова'),
    (23, 'Руслан', 'Каримов'),
    (24, 'Диана', 'Галимова'),
    (25, 'Павел', 'Громов'),
    (26, 'Юлия', 'Крылова'),
    (27, 'Владислав', 'Осипов'),
    (28, 'Елизавета', 'Захарова'),
    (29, 'Матвей', 'Богданов'),
    (30, 'Вероника', 'Романова');

-- 5. Each student belongs to at least one group.
INSERT INTO student_group (student_id, group_id)
SELECT id, CASE
    WHEN id <= 8 THEN 1
    WHEN id <= 16 THEN 2
    WHEN id <= 23 THEN 3
    ELSE 4
END
FROM student;

-- Five students also attend a second group.
INSERT INTO student_group (student_id, group_id) VALUES
    (2, 2), (7, 3), (12, 4), (19, 1), (26, 3);

-- 6. Three courses per group; two groups per course.
INSERT INTO course_group (course_id, group_id) VALUES
    (1, 1), (2, 1), (5, 1),
    (1, 2), (3, 2), (5, 2),
    (2, 3), (4, 3), (6, 3),
    (3, 4), (4, 4), (6, 4);

-- 7. Two weeks of lessons, each lasting 90 minutes.
-- Each group has its own weekday and three non-overlapping slots.
-- Teachers are derived from the assigned course, not duplicated manually.
WITH assigned_courses AS (
    SELECT cg.group_id, cg.course_id, c.teacher_id,
           row_number() OVER (PARTITION BY cg.group_id ORDER BY cg.course_id) AS slot
    FROM course_group cg
    JOIN course c ON c.id = cg.course_id
), lesson_times AS (
    SELECT a.group_id, a.course_id, a.teacher_id,
           TIMESTAMP '2026-12-07 10:00:00'
               + ((a.group_id - 1) + w.day_offset) * INTERVAL '1 day'
               + (a.slot - 1) * INTERVAL '2 hours' AS starts_at
    FROM assigned_courses a
    CROSS JOIN (VALUES (0), (7)) AS w(day_offset)
)
INSERT INTO schedule (group_id, course_id, teacher_id, start_date_time, end_date_time)
SELECT group_id, course_id, teacher_id, starts_at, starts_at + INTERVAL '90 minutes'
FROM lesson_times
ORDER BY starts_at, group_id, course_id;

-- 8. Explicit IDs must not cause collisions in future Hibernate inserts.
ALTER TABLE teacher ALTER COLUMN id RESTART WITH 7;
ALTER TABLE study_groups ALTER COLUMN id RESTART WITH 5;
ALTER TABLE course ALTER COLUMN id RESTART WITH 7;
ALTER TABLE student ALTER COLUMN id RESTART WITH 31;
ALTER TABLE schedule ALTER COLUMN id RESTART WITH 25;

-- 9. Verify counts and business rules before committing.
DO $$
BEGIN
    IF (SELECT count(*) FROM teacher) <> 6
        OR (SELECT count(*) FROM study_groups) <> 4
        OR (SELECT count(*) FROM course) <> 6
        OR (SELECT count(*) FROM student) <> 30
        OR (SELECT count(*) FROM student_group) <> 35
        OR (SELECT count(*) FROM course_group) <> 12
        OR (SELECT count(*) FROM schedule) <> 24 THEN
        RAISE EXCEPTION 'Unexpected seed row counts';
    END IF;

    IF EXISTS (
        SELECT 1 FROM student s
        WHERE NOT EXISTS (SELECT 1 FROM student_group sg WHERE sg.student_id = s.id)
    ) THEN
        RAISE EXCEPTION 'A student has no group';
    END IF;

    IF EXISTS (
        SELECT 1 FROM schedule s
        JOIN course c ON c.id = s.course_id
        WHERE s.start_date_time >= s.end_date_time
           OR s.teacher_id <> c.teacher_id
           OR NOT EXISTS (
                SELECT 1 FROM course_group cg
                WHERE cg.course_id = s.course_id AND cg.group_id = s.group_id
           )
    ) THEN
        RAISE EXCEPTION 'Invalid lesson time or relation';
    END IF;

    IF EXISTS (
        SELECT 1 FROM schedule a
        JOIN schedule b ON a.id < b.id
            AND (a.teacher_id = b.teacher_id OR a.group_id = b.group_id)
            AND a.start_date_time < b.end_date_time
            AND a.end_date_time > b.start_date_time
    ) THEN
        RAISE EXCEPTION 'Overlapping lessons';
    END IF;
END $$;

COMMIT;

SELECT 'teacher' AS table_name, count(*) AS total FROM teacher
UNION ALL SELECT 'student', count(*) FROM student
UNION ALL SELECT 'study_groups', count(*) FROM study_groups
UNION ALL SELECT 'course', count(*) FROM course
UNION ALL SELECT 'schedule', count(*) FROM schedule
UNION ALL SELECT 'student_group', count(*) FROM student_group
UNION ALL SELECT 'course_group', count(*) FROM course_group;
