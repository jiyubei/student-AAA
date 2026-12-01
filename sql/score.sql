-- ============================================================
-- 学生成绩管理系统 数据库初始化脚本（MySQL 8.0+）
-- ============================================================

CREATE DATABASE IF NOT EXISTS score_system DEFAULT CHARACTER SET utf8mb4;
USE score_system;

DROP TABLE IF EXISTS t_score;
CREATE TABLE t_score (
    id           INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    sno          VARCHAR(20)  NOT NULL COMMENT '学号',
    student_name VARCHAR(50)  NOT NULL COMMENT '学生姓名',
    course_name  VARCHAR(100) NOT NULL COMMENT '课程名称',
    score        DECIMAL(5,1) DEFAULT NULL COMMENT '成绩(0-100)',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间',
    update_by    VARCHAR(50)  DEFAULT NULL COMMENT '最后修改人',
    update_time  DATETIME     DEFAULT NULL COMMENT '最后修改时间',
    UNIQUE KEY uk_sno_course (sno, course_name)
) ENGINE=InnoDB COMMENT='成绩表';

INSERT INTO t_score (sno, student_name, course_name, score) VALUES
('20240001', '张三', 'Java程序设计', 88.5),
('20240001', '张三', 'JavaEE开发',    92.0),
('20240002', '李四', '数据结构',      76.5),
('20240003', '王五', '数据库原理',    85.0);

DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(64)  NOT NULL COMMENT 'MD5 摘要',
    role     VARCHAR(20)  DEFAULT 'teacher'
) ENGINE=InnoDB COMMENT='用户表';

-- teacher / 123456 的 MD5
INSERT INTO t_user (username, password, role) VALUES ('teacher', 'e10adc3949ba59abbe56e057f20f883e', 'teacher');
