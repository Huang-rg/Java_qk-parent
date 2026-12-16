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