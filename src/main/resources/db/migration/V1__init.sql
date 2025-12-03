
CREATE TABLE t_group (
    id BIGSERIAL PRIMARY KEY,
    year INTEGER NOT NULL,
    name VARCHAR(255)
);


CREATE TABLE t_course (
    id BIGSERIAL PRIMARY KEY,
    credits INTEGER NOT NULL,
    title VARCHAR(255)
);


CREATE TABLE t_student (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    age INTEGER NOT NULL,

    email VARCHAR(255)
);


CREATE TABLE t_student_course (
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES t_student(id),
    FOREIGN KEY (course_id) REFERENCES t_course(id)
);


ALTER TABLE t_student
ADD COLUMN group_id BIGINT;

ALTER TABLE t_student
ADD CONSTRAINT FK_student_group FOREIGN KEY (group_id) REFERENCES t_group(id);
