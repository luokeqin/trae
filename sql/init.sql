
CREATE DATABASE IF NOT EXISTS example_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE example_db;

DROP TABLE IF EXISTS sys_personnel;

CREATE TABLE sys_personnel (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) COMMENT '性别',
    age INT COMMENT '年龄',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    department VARCHAR(100) COMMENT '部门',
    position VARCHAR(100) COMMENT '职位',
    hire_date DATE COMMENT '入职日期',
    status VARCHAR(20) DEFAULT '在职' COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='人员信息表';

INSERT INTO sys_personnel (name, gender, age, phone, email, department, position, hire_date, status) VALUES
('张三', '男', 28, '13800138001', 'zhangsan@example.com', '技术部', '开发工程师', '2022-01-15', '在职'),
('李四', '女', 32, '13800138002', 'lisi@example.com', '市场部', '市场经理', '2020-05-20', '在职'),
('王五', '男', 26, '13800138003', 'wangwu@example.com', '人事部', 'HR专员', '2023-03-10', '在职'),
('赵六', '女', 30, '13800138004', 'zhaoliu@example.com', '财务部', '会计', '2021-07-08', '在职'),
('钱七', '男', 35, '13800138005', 'qianqi@example.com', '技术部', '架构师', '2019-11-12', '在职');
