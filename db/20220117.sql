create table user (
    user_id bigint not null primary key auto_increment comment '用户ID',
    user_mobile varchar(11) not null comment '用户手机号',
    user_password varchar(64) comment '用户密码',
    user_name varchar(30) comment '用户昵称',
    user_sex tinyint not null default 0 comment '用户性别 0-报名 1-男 2-女',
    user_avatar varchar(255) comment '用户头像',
    user_brief varchar(200) comment '用户简介',
    user_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    user_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间',
    constraint uni_idx_mobile unique (user_mobile)
) comment '用户信息表' charset=utf8mb4;

create table feedback (
    fb_id bigint not null primary key auto_increment comment '反馈ID',
    fb_user_id bigint not null comment '用户ID',
    fb_type tinyint not null default 0 comment '反馈类型',
    fb_content text not null comment '反馈内容',
    fb_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    fb_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
)comment '用户反馈表' charset=utf8mb4;

create table storyNote (
    note_id bigint not null primary key auto_increment comment '笔记ID',
    note_user_id bigint not null comment '用户ID',
    note_type tinyint not null default 0 comment '笔记类型',
    note_title varchar(50) not null comment '笔记标题',
    note_content text not null comment '笔记内容',
    note_img varchar(1000) comment '笔记图片',
    note_story_id bigint not null default 0 comment '故事ID',
    note_visibility int not null default 0 comment '可见度 0-广场 1-故事内 2-自己可见',
    note_top tinyint not null default 0 comment '置顶 0-否 1-是',
    note_view_count int not null default 0 comment '浏览次数',
    note_comment_count int not null default 0 comment '评论次数',
    note_like_count int not null default 0 comment '点赞次数',
    note_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    note_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '笔记信息表' charset=utf8mb4;

create table `like` (
    like_id bigint not null primary key auto_increment comment '点赞ID',
    like_user_id bigint not null comment '用户ID',
    like_type tinyint not null default 0 comment '点赞类型',
    like_target_id bigint not null comment '点赞目标ID',
    like_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    like_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '点赞表' charset=utf8mb4;

create table comment (
    comment_id bigint not null primary key auto_increment comment '点赞ID',
    comment_user_id bigint not null comment '用户ID',
    comment_note_id bigint not null comment '笔记ID',
    comment_type tinyint not null default 0 comment '点赞类型',
    comment_target_id bigint comment '点赞目标ID',
    comment_target_user_id bigint comment '点赞目标用户ID',
    comment_content varchar(255) comment '评论内容',
    comment_reply_count int not null default 0 comment '回复数量',
    comment_like_count int not null default 0 comment '点赞数量',
    comment_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    comment_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '评论表' charset=utf8mb4;

create table story (
    story_id bigint not null primary key auto_increment comment '故事ID',
    story_admin_id bigint not null comment '管理员ID',
    story_code varchar(10) comment '唯一标识',
    story_type tinyint not null default 0 comment '故事类型',
    story_name varchar(20) not null comment '故事名称',
    story_cover varchar(255) comment '故事封面',
    story_desc varchar(255) comment '故事描述',
    story_tag_name varchar(50) comment '标签',
    story_readonly tinyint not null default 0 comment '是不是只读 0-否 1-是',
    story_begin_time datetime comment '开始时间',
    story_end_time datetime comment '开始时间',
    story_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    story_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '故事信息表' charset=utf8mb4;

create table story_user (
    su_id bigint not null primary key auto_increment comment '故事ID',
    su_story_id bigint not null ,
    su_user_id bigint not null,
    su_story_begin_time datetime comment '故事开始时间',
    su_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    su_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '故事成员表' charset=utf8mb4;

create table story_photo (
    sp_id bigint not null primary key auto_increment comment '故事ID',
    sp_story_id bigint not null ,
    sp_user_id bigint not null,
    sp_url varchar(255) not null,
    sp_md5 varchar(255) ,
    sp_size int not null default 0,
    sp_width int not null default 0,
    sp_height int not null default 0,
    sp_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    sp_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '故事照片表' charset=utf8mb4;

create table story_record (
    sr_id bigint not null primary key auto_increment comment '记录ID',
    sr_story_id bigint not null ,
    sr_user_id bigint not null,
    sr_content varchar(1000) ,
    sr_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    sr_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '故事记录表' charset=utf8mb4;

create table story_record_photo (
    srp_id bigint not null primary key auto_increment comment '记录ID',
    srp_sr_id bigint not null ,
    srp_sp_id bigint not null ,
    srp_url varchar(500) ,
    srp_create_time datetime DEFAULT CURRENT_TIMESTAMP comment '创建时间',
    srp_update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间'
) comment '故事记录照片表' charset=utf8mb4;

alter table `like` add unique index uni_like(`like_user_id`, `like_type`, `like_target_id`);

INSERT INTO `user` VALUES (1, '18888888888', NULL, '轻往', 0, 'http://qn.story.lingye.site/avatar/4/1669802332093.jpg', NULL, '2022-11-30 17:56:01', '2022-11-30 17:58:56');

INSERT INTO `story` VALUES (1, 1, '10000', 0, '示例足迹', 'http://qn.story.lingye.site/story/cover/4/1669802721869.jpg', '欢迎来到轻往～', '', 1, '2022-11-30 18:03:06', NULL, '2022-11-30 18:05:29', '2022-11-30 18:35:07');

INSERT INTO `story_user` VALUES (1, 1, 1, '2022-11-30 18:03:06', '2022-11-30 19:40:26', '2022-11-30 19:40:25');

INSERT INTO `storyNote` VALUES (1, 1, 0, '主要功能介绍', '足迹功能：\n记录人生中的大事件\n笔记功能：\n记录分享心得感悟', '[]', 0, 0, 1, 0, 0, 0, '2022-11-30 18:02:50', '2022-11-30 18:02:50');
INSERT INTO `storyNote` VALUES (2, 1, 0, '足迹功能介绍', '足迹内部可以发布动态，动态中的图片会保存到图片墙。', '[]', 1, 1, 0, 0, 0, 0, '2022-11-30 18:20:20', '2022-11-30 18:20:20');