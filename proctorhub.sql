DROP DATABASE IF EXISTS proctor_hub
CREATE DATABASE IF NOT EXISTS proctor_hub;
USE proctor_hub;

create table if not exists course
(
course_id    int auto_increment
primary key,
professor_id int          not null,
course_code  varchar(10)  not null,
course_name  varchar(150) not null
);

create table if not exists exam
(
exam_id     int auto_increment
primary key,
title       varchar(100) not null,
exam_format varchar(50)  not null,
duration    smallint     not null,
due_date    datetime     not null
);

create table if not exists role
(
role_id   int         not null
primary key,
role_name varchar(45) null,
constraint role_id
unique (role_id),
constraint role_name
unique (role_name)
);

create table if not exists user_role
(
institution_id varchar(20) not null
primary key,
role_id        int         not null,
constraint institution_id
unique (institution_id),
constraint role_id
foreign key (role_id) references role (role_id)
);

create table if not exists user
(
user_id         int auto_increment
primary key,
email           varchar(255)         not null,
password_hash   varchar(72)          not null,
verified_status tinyint(1) default 0 not null,
role_id         int                  null,
institution_id  varchar(20)          not null,
first_name      varchar(100)         null,
last_name       varchar(100)         null,
created_at      timestamp            null,
constraint email
unique (email),
constraint password_hash
unique (password_hash),
constraint institution_id
foreign key (institution_id) references user_role (institution_id),
constraint role_id_fk
foreign key (role_id) references role (role_id)
);

create or replace view dc_info_view as
select `u`.`email`          AS `email`,
`u`.`first_name`     AS `first_name`,
`u`.`last_name`      AS `last_name`,
`u`.`institution_id` AS `institution_id`,
`u`.`role_id`        AS `role_id`
from ((`proctor_hub`.`user` `u` join `proctor_hub`.`user_role` `ur`
       on ((`u`.`institution_id` = `ur`.`institution_id`))) join `proctor_hub`.`role` `r`
      on ((`ur`.`role_id` = `r`.`role_id`)))
where (`r`.`role_name` = 'disability_counselor');

create or replace view professor_info_view as
select `u`.`email`          AS `email`,
`u`.`first_name`     AS `first_name`,
`u`.`last_name`      AS `last_name`,
`u`.`institution_id` AS `institution_id`,
`u`.`role_id`        AS `role_id`
from ((`proctor_hub`.`user` `u` join `proctor_hub`.`user_role` `ur`
       on ((`u`.`institution_id` = `ur`.`institution_id`))) join `proctor_hub`.`role` `r`
      on ((`ur`.`role_id` = `r`.`role_id`)))
where (`r`.`role_name` = 'professor');

create or replace view student_info_view as
select `u`.`email`          AS `email`,
`u`.`first_name`     AS `first_name`,
`u`.`last_name`      AS `last_name`,
`u`.`institution_id` AS `institution_id`,
`u`.`role_id`        AS `role_id`
from ((`proctor_hub`.`user` `u` join `proctor_hub`.`user_role` `ur`
       on ((`u`.`institution_id` = `ur`.`institution_id`))) join `proctor_hub`.`role` `r`
      on ((`ur`.`role_id` = `r`.`role_id`)))
where (`r`.`role_name` = 'student');
