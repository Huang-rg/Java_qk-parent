-- 创建数据库qk
create
database qk;
-- 使用数据库qk
use qk;

-- 部门表
create table dept
(
    id          int unsigned primary key auto_increment comment '部门id，主键',
    name        varchar(10) not null unique comment '部门名称',
    status      tinyint unsigned not null default 1 comment '状态：0-停用，1-正常',
    create_time datetime    not null comment '创建时间',
    update_time datetime    not null comment '修改时间'
) comment '部门信息表';

-- 添加部门数据
 insert into qk.dept (name, create_time, update_time) values('部门1', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门2', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门3', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门4', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门5', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门6', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门7', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门8', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门9', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门10', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门11', now(), now());
 insert into qk.dept (name, create_time, update_time) values('部门12', now(), now());

 COMMIT;

SELECT * FROM qk.dept;

SELECT id, status, HEX(status) FROM qk.dept LIMIT 3;

SELECT COUNT(*) FROM qk.dept WHERE status = 1;