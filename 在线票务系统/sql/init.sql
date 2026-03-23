-- 在线票务系统数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS ticket_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ticket_system;

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user' COMMENT 'user-普通用户, admin-管理员',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 活动表
CREATE TABLE IF NOT EXISTS activities (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '活动名称',
    description TEXT COMMENT '活动描述',
    ticket_type VARCHAR(50) NOT NULL COMMENT '票种',
    price DECIMAL(10,2) NOT NULL COMMENT '票价',
    total_stock INT NOT NULL COMMENT '初始总库存',
    remain_stock INT NOT NULL COMMENT '剩余库存',
    start_time DATETIME NOT NULL COMMENT '活动开始时间',
    end_time DATETIME NOT NULL COMMENT '活动结束时间',
    status VARCHAR(20) NOT NULL DEFAULT 'upcoming' COMMENT 'upcoming-即将开始, ongoing-进行中, ended-已结束',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 订单表
CREATE TABLE IF NOT EXISTS orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL UNIQUE COMMENT '订单编号',
    user_id INT NOT NULL,
    activity_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    total_price DECIMAL(10,2) NOT NULL COMMENT '总价',
    status VARCHAR(20) NOT NULL DEFAULT 'success' COMMENT 'success-成功, failed-失败',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (activity_id) REFERENCES activities(id)
);

-- 交易日志表
CREATE TABLE IF NOT EXISTS transaction_logs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    activity_id INT NOT NULL,
    order_no VARCHAR(50) COMMENT '订单编号',
    action VARCHAR(50) NOT NULL COMMENT '操作类型',
    result VARCHAR(20) NOT NULL COMMENT 'success-成功, failed-失败',
    message TEXT COMMENT '详细信息',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (activity_id) REFERENCES activities(id)
);

-- 插入默认管理员账户 (密码: admin123)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');

-- 插入测试用户 (密码: 123456)
INSERT INTO users (username, password, role) VALUES ('user1', '123456', 'user');
INSERT INTO users (username, password, role) VALUES ('user2', '123456', 'user');

-- 插入测试活动数据
INSERT INTO activities (name, description, ticket_type, price, total_stock, remain_stock, start_time, end_time, status) VALUES 
('2025新年演唱会', '跨年演唱会门票抢购', 'VIP票', 888.00, 100, 100, '2025-12-31 20:00:00', '2025-01-01 01:00:00', 'ongoing'),
('春节联欢晚会', '春节特别演出', '普通票', 299.00, 500, 500, '2025-01-28 19:00:00', '2025-01-28 23:00:00', 'upcoming'),
('周杰伦演唱会', '周杰伦世界巡回演唱会', '内场票', 1288.00, 200, 200, '2025-02-14 19:30:00', '2025-02-14 22:30:00', 'upcoming');
