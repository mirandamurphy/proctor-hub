DROP SCHEMA IF EXISTS proctor_hub

CREATE SCHEMA IF NOT EXISTS proctor_hub;
USE proctor_hub;

CREATE TABLE IF NOT EXISTS role
(
role_id   int         NOT NULL PRIMARY KEY,
role_name varchar(45) NULL,
CONSTRAINT role_id UNIQUE (role_id),
CONSTRAINT role_name UNIQUE (role_name)
);

INSERT INTO role (role_id, role_name)
values  (1, 'admin'),
(2, 'disability_counselor'),
(3, 'professor'),
(4, 'student');


CREATE TABLE IF NOT EXISTS user_role
(
institution_id varchar(20) NOT NULL PRIMARY KEY,
role_id        int         NOT NULL,
CONSTRAINT institution_id UNIQUE (institution_id),
CONSTRAINT role_id FOREIGN KEY (role_id) REFERENCES role (role_id)
);

INSERT INTO user_role (institution_id, role_id)
values  ('2945541', 2),
('2958213', 2),
('2972478', 2),
('3125060', 3),
('3417559', 3),
('3567502', 3),
('3583216', 3),
('3636038', 3),
('3690407', 3),
('3698785', 3),
('3855020', 3),
('3927912', 3),
('4031675', 4),
('4031794', 4),
('4062723', 4),
('4073263', 4),
('4100116', 4),
('4101398', 4),
('4102611', 4),
('4105128', 4),
('4136665', 4),
('4138391', 4),
('4145336', 4),
('4165523', 4),
('4170588', 4),
('4187288', 4),
('4198501', 4),
('4200432', 4),
('4219661', 4),
('4230051', 4),
('4244287', 4),
('4247200', 4),
('4255539', 4),
('4262102', 4),
('4283667', 4),
('4335815', 4),
('4359327', 4),
('4362498', 4),
('4365708', 4),
('4368990', 4),
('4392487', 4),
('4419416', 4),
('4420272', 4),
('4449081', 4),
('4449838', 4),
('4467686', 4),
('4496528', 4),
('4511603', 4),
('4543902', 4),
('4560448', 4),
('4568540', 4),
('4571950', 4),
('4585360', 4),
('4597856', 4),
('4601424', 4),
('4636506', 4),
('4641373', 4),
('4645683', 4),
('4645782', 4),
('4650164', 4),
('4713648', 4),
('4732876', 4),
('4738850', 4),
('4752609', 4),
('4802225', 4),
('4812575', 4),
('4813658', 4),
('4870261', 4),
('4872809', 4),
('4923667', 4),
('4984968', 4);


CREATE TABLE IF NOT EXISTS course
(
course_id    int AUTO_INCREMENT PRIMARY KEY,
course_code  varchar(10)  NOT NULL,
course_name  varchar(150) NOT NULL
);


CREATE TABLE IF NOT EXISTS exam
(
exam_id     int AUTO_INCREMENT PRIMARY KEY,
title       varchar(100) NOT NULL,
exam_format varchar(50)  NOT NULL,
duration    smallint     NOT NULL,
due_date    datetime     NOT NULL
);


CREATE TABLE IF NOT EXISTS user
(
user_id         int AUTO_INCREMENT PRIMARY KEY,
email           varchar(255)         NOT NULL,
password_hash   varchar(72)          NOT NULL,
verified_status tinyint(1) DEFAULT 0 NOT NULL,
role_id         int                  NULL,
institution_id  varchar(20)          NOT NULL,
first_name      varchar(100)         NULL,
last_name       varchar(100)         NULL,
created_at      timestamp            NULL,
CONSTRAINT email UNIQUE (email),
CONSTRAINT password_hash UNIQUE (password_hash),
CONSTRAINT institution_id FOREIGN KEY (institution_id) REFERENCES user_role (institution_id),
CONSTRAINT role_id_fk FOREIGN KEY (role_id) REFERENCES role (role_id)
);

INSERT INTO user (user_id, email, password_hash, verified_status, role_id, institution_id, first_name, last_name, created_at)
values  (27, 'taylorsmith@gmail.com', '$2a$10$RkEbmS.uCzd/GjgQdPvt4Ou3Q.NjqgoMguriFaUcv/BOWe4TX7l2i', 1, 4, '4247200', 'Taylor', 'Smith', null);


CREATE VIEW dc_info_view AS
SELECT u.email, u.first_name, u.last_name, u.institution_id, u.role_id
FROM user u
JOIN user_role ur ON u.institution_id = ur.institution_id
JOIN role r ON ur.role_id = r.role_id
WHERE r.role_name = 'disability_counselor';

CREATE VIEW professor_info_view AS
SELECT u.email, u.first_name, u.last_name, u.institution_id, u.role_id
FROM user u
JOIN user_role ur ON u.institution_id = ur.institution_id
JOIN role r ON ur.role_id = r.role_id
WHERE r.role_name = 'professor';

CREATE VIEW student_info_view AS
SELECT u.email, u.first_name, u.last_name, u.institution_id, u.role_id
FROM user u
JOIN user_role ur ON u.institution_id = ur.institution_id
JOIN role r ON ur.role_id = r.role_id
WHERE r.role_name = 'student';