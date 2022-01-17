create table user (
    user_id bigint not null primary key auto_increment comment '用户ID',
    user_mobile varchar(11) not null comment '用户手机号',
    user_passwd varchar(20) comment '用户密码',
    user_name varchar(30) comment '用户昵称',
    user_sex tinyint not null default 0 comment '用户性别 0-报名 1-男 2-女',
    user_avatar varchar(255) comment '用户头像',
    user_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    user_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间',
    constraint uni_idx_mobile unique (user_mobile)
) comment '用户信息表' charset=utf8mb4;