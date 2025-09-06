
create database document_management;
use document_management;
create table apply_file
(
    applyId   int auto_increment
        primary key,
    fileName  varchar(20)   not null,
    applyUser varchar(20)   not null,
    fileSize  bigint        not null,
    text      varchar(2000) not null,
    applyTime datetime      not null,
    stats     varchar(20)   not null
);

create table applyid_fileid
(
    applyId int not null,
    fileId  int not null
);

create table audit_file_user
(
    applyId   int         not null
        primary key,
    auditUser varchar(20) not null,
    auditTime datetime    not null
);

create table backups_file
(
    file_id     int           not null
        primary key,
    file_name   varchar(20)   not null,
    user_name   varchar(20)   not null,
    file_size   bigint        not null,
    text        varchar(2000) not null,
    create_time datetime      not null,
    corr_time   datetime      not null
);

create table down_file_store
(
    fileId     int           not null,
    fileName   varchar(20)   not null,
    userName   varchar(20)   not null,
    text       varchar(2000) not null,
    fileSize   bigint        not null,
    createTime datetime      null,
    corrTime   datetime      not null
);

create index idx_user_id
    on down_file_store (fileId);

create table download_file
(
    downLoadId   int auto_increment
        primary key,
    userId       int      not null,
    fileId       int      not null,
    downLoadTime datetime not null
);

create index fk_parent_id2
    on download_file (fileId);

create index userId
    on download_file (userId);

create table file
(
    fileId     int auto_increment
        primary key,
    fileName   varchar(100)  not null,
    userName   varchar(20)   not null,
    fileSize   bigint        not null,
    text       varchar(2000) not null,
    createTime datetime      not null,
    corrTime   datetime      not null
);

create table recent_file
(
    recentId  int auto_increment
        primary key,
    loginName varchar(20) not null,
    fileId    int         not null,
    constraint recent_file_ibfk_2
        foreign key (fileId) references file (fileId)
            on delete cascade
);

create index userId
    on recent_file (loginName);

create table recycle_file
(
    recycleId   int auto_increment
        primary key,
    loginName   varchar(20) not null,
    fileId      int         not null,
    recycleTime datetime    not null,
    constraint recycle_file_backups_file__fk
        foreign key (fileId) references backups_file (file_id)
);

create index userId
    on recycle_file (loginName);

create table role
(
    roleId int         not null
        primary key,
    role   varchar(20) not null
);

create table user
(
    userId    int auto_increment
        primary key,
    userName  varchar(50) not null,
    loginName varchar(50) not null,
    password  varchar(50) not null,
    phone     varchar(20) not null,
    roleId    int         not null
);

create table user_role
(
    userId int not null,
    roleId int not null,
    primary key (userId, roleId),
    constraint fk_user_role_role
        foreign key (roleId) references role (roleId),
    constraint fk_user_role_user
        foreign key (userId) references user (userId)
)
    charset = gbk;
insert into role(roleId, role) VALUES (1,'系统管理员');
insert into role(roleId, role) VALUES (2,'教师');
insert into role(roleId, role) VALUES (3,'学生');
insert into user(userId, userName, loginName, password, phone, roleId) VALUES (1,'熊国权','xgq','888888','17876872031',1);
insert into user(userId, userName, loginName, password, phone, roleId) VALUES (2,'蒋丞','jc','888888','17876872032',2);
insert into user(userId, userName, loginName, password, phone, roleId) VALUES (3,'顾飞','gf','888888','17876872033',3);

INSERT INTO file (fileId, fileName, userName, fileSize, text, createTime, corrTime) VALUES

                                                                                        (1, '数据结构', '人才', 200, '（1）要求对文档信息进行常规管理，具体管理功能', '2025-06-04 09:42:10', '2025-06-11 09:48:53'),
                                                                                        (2, '恋爱手册', '熊国权', 200, '（1）要求对文档信息进行常规管理，具体管理功能', '2025-05-05 13:15:50', '2025-06-11 09:57:50'),
                                                                                        (3, '计科一班', '张安亮', 20, '广告', '2025-06-06 17:08:21', '2025-06-07 03:39:13'),
                                                                                        (4, '大学生生存手册', '张安亮', 20, '还没', '2025-06-06 17:10:41', '2025-06-11 09:57:47'),
                                                                                        (5, '大学生恋爱手册', '熊国权', 20, '狗都不谈', '2025-06-07 11:50:08', '2025-06-07 14:11:19'),
                                                                                        (6, '计算机网络', '小米', 200, '急急急急急急急急解决', '2025-06-07 14:06:53', '2025-06-07 14:07:24'),
                                                                                        (7, '语文', '张安亮', 20, '少时诵诗书', '2025-06-11 09:57:58', '2025-06-11 09:58:09');
INSERT INTO apply_file (applyId, fileName, applyUser, fileSize, text, applyTime, stats) VALUES
                                                                                            (12, '语文', '张安亮', 20, '少时诵诗书', '2025-06-07 12:27:13', '已审批'),
                                                                                            (13, '高等数学', '张安亮', 20, '求根公式v', '2025-06-07 13:20:25', '未审批'),
                                                                                            (14, '计算机网络', '小米', 200, '急急急急急急急急解决', '2025-06-07 14:06:23', '已审批');
INSERT INTO applyid_fileid (applyId, fileId) VALUES
                                                 (1, 5),
                                                 (2, 4),
                                                 (3, 10),
                                                 (4, 14),
                                                 (5, 12);
INSERT INTO audit_file_user (applyId, auditUser, auditTime) VALUES
                                                                (4, '熊国权', '2025-06-06 17:10:41'),
                                                                (5, '熊国权', '2025-06-06 17:08:21'),
                                                                (6, '熊国权', '2025-06-06 17:24:41'),
                                                                (9, '熊国权', '2025-06-07 03:59:05'),
                                                                (10, '熊国权', '2025-06-07 11:50:08'),
                                                                (12, '熊国权', '2025-06-11 09:57:58'),
                                                                (14, '熊国权', '2025-06-07 14:06:53');
INSERT INTO backups_file (file_id, file_name, user_name, file_size, text, create_time, corr_time) VALUES
                                                                                                      (53, '打几把', '张安亮', 20, '打几vsegg', '2025-06-07 11:19:18', '2025-06-07 11:19:18'),
                                                                                                      (54, '打几把', '张安亮', 20, '打几vs', '2025-06-07 11:36:54', '2025-06-07 11:36:54'),
                                                                                                      (55, 'dasd', '张安亮', 52, 'c', '2025-06-07 11:36:57', '2025-06-07 11:36:57');
INSERT INTO down_file_store (fileId, fileName, userName, fileSize, text, createTime, corrTime) VALUES
                                                                                                (1, '数据结构', '人才', 200, '你好', '2025-06-04 09:42:10', '2025-06-05 11:32:51'),
                                                                                                (2, '恋爱手册', '熊国权', 200, '你好', '2025-05-05 13:15:50', '2025-06-05 11:32:18');
INSERT INTO download_file (downLoadId, userId, fileId, downLoadTime) VALUES
                                                                           (2, 1, 1, '2025-06-06 02:39:47'),
                                                                           (21, 17, 1, '2025-06-07 14:05:35'),
                                                                           (22, 17, 20, '2025-06-07 14:05:38'),
                                                                           (24, 3, 20, '2025-06-08 14:56:55'),
                                                                           (25, 3, 1, '2025-06-11 08:38:39');
INSERT INTO recent_file (recentId, loginName, fileId) VALUES
                                                            (1, '人才', 1),
                                                            (2, '熊国权', 20),
                                                            (3, '张安亮', 44),
                                                            (4, '张安亮', 45),
                                                            (5, '熊国权', 56),
                                                            (6, '小米', 60),
                                                            (7, '张安亮', 63);
INSERT INTO recycle_file (recycleId, loginName, fileId, recycleTime) VALUES
                                                                        (50, '熊国权', 53, '2025-06-07 11:20:10'),
                                                                        (51, '张安亮', 54, '2025-06-07 11:48:49'),
                                                                        (52, '张安亮', 55, '2025-06-07 11:48:52');
INSERT INTO user_role (userId, roleId) VALUES
                                           (2, 1),
                                           (1, 2),
                                           (3, 3),
                                           (17, 3);


