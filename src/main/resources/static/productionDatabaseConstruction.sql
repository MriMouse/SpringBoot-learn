-- 删除表 (按依赖关系调整顺序)
DROP TABLE IF EXISTS inventory;
DROP TABLE IF EXISTS shoe;
DROP TABLE IF EXISTS brand;
DROP TABLE IF EXISTS color;
DROP TABLE IF EXISTS shoes_size;
DROP TABLE IF EXISTS shoes_type;

-- 创建品牌表 (带自增ID)
CREATE TABLE brand
(
    brand_id       INT AUTO_INCREMENT PRIMARY KEY,
    brand_name     VARCHAR(1024) NOT NULL,
    brand_remark   VARCHAR(1024),
    brand_disabled TINYINT(1)    NOT NULL DEFAULT 0
) ENGINE = InnoDB;

-- 创建颜色表 (带自增ID)
CREATE TABLE color
(
    color_id       INT AUTO_INCREMENT PRIMARY KEY,
    color_name     VARCHAR(1024) NOT NULL,
    color_disabled TINYINT(1)    NOT NULL DEFAULT 0,
    color_remark   VARCHAR(1024)
) ENGINE = InnoDB;

-- 创建鞋类表 (带自增ID)
CREATE TABLE shoes_type
(
    type_id       INT AUTO_INCREMENT PRIMARY KEY,
    type_name     VARCHAR(1024) NOT NULL,
    type_remark   VARCHAR(1024) NOT NULL,
    type_disabled TINYINT(1)    NOT NULL DEFAULT 0
) ENGINE = InnoDB;

-- 创建尺码表 (带自增ID)
CREATE TABLE shoes_size
(
    size_id       INT AUTO_INCREMENT PRIMARY KEY,
    size          INT           NOT NULL,
    size_disabled TINYINT(1)    NOT NULL DEFAULT 0,
    size_remark   VARCHAR(1024) NOT NULL
) ENGINE = InnoDB;

-- 创建鞋子表 (带自增ID)
CREATE TABLE shoe
(
    shoe_id        INT AUTO_INCREMENT PRIMARY KEY,
    type_id        INT,
    brand_id       INT,
    color_id       INT,
    serial_number  VARCHAR(64)    NOT NULL,
    name           VARCHAR(1024)  NOT NULL,
    price          DECIMAL(10, 2) NOT NULL,
    discount_price DECIMAL(10, 2) NOT NULL,
    launch_date    DATE           NOT NULL,
    image_url      VARCHAR(1024)  NOT NULL,
    origin         VARCHAR(1024)  NOT NULL,
    description    VARCHAR(1024),
    sales_volume   INT            NOT NULL DEFAULT 0,
    points         INT            NOT NULL DEFAULT 0,
    shoe_disabled  TINYINT(1)     NOT NULL DEFAULT 0,
    UNIQUE KEY uniq_serial (serial_number) -- 添加序列号唯一约束
) ENGINE = InnoDB;

-- 创建库存表 (复合主键，不需要自增)
CREATE TABLE inventory
(
    shoe_id          INT NOT NULL,
    size_id          INT NOT NULL,
    inventory_number INT NOT NULL DEFAULT 0,
    PRIMARY KEY (shoe_id, size_id)
) ENGINE = InnoDB;

-- 添加外键约束
ALTER TABLE shoe
    ADD CONSTRAINT fk_shoe_brand FOREIGN KEY (brand_id) REFERENCES brand (brand_id) ON UPDATE RESTRICT ON DELETE SET NULL,
    ADD CONSTRAINT fk_shoe_type FOREIGN KEY (type_id) REFERENCES shoes_type (type_id) ON UPDATE RESTRICT ON DELETE SET NULL,
    ADD CONSTRAINT fk_shoe_color FOREIGN KEY (color_id) REFERENCES color (color_id) ON UPDATE RESTRICT ON DELETE SET NULL;

ALTER TABLE inventory
    ADD CONSTRAINT fk_inventory_shoe FOREIGN KEY (shoe_id) REFERENCES shoe (shoe_id) ON UPDATE CASCADE ON DELETE CASCADE,
    ADD CONSTRAINT fk_inventory_size FOREIGN KEY (size_id) REFERENCES shoes_size (size_id) ON UPDATE RESTRICT ON DELETE RESTRICT;

-- 创建索引
ALTER TABLE shoe
    ADD INDEX idx_brand (brand_id),
    ADD INDEX idx_type (type_id),
    ADD INDEX idx_color (color_id),
    ADD INDEX idx_launch_date (launch_date);

ALTER TABLE inventory
    ADD INDEX idx_inventory_size (size_id);

-- 插入品牌数据
INSERT INTO brand (brand_name, brand_remark, brand_disabled)
VALUES ('Nike', '全球知名运动品牌，以其创新设计和高品质运动鞋著称', 0),
       ('Adidas', '德国运动品牌，专注于运动鞋和运动装备的研发与制造', 0),
       ('New Balance', '美国运动品牌，以舒适度和专业跑鞋闻名', 0);

-- 插入颜色数据
INSERT INTO color (color_name, color_remark, color_disabled)
VALUES ('Black', '经典黑色，适合各种场合', 0),
       ('White', '纯白色，简约时尚', 0),
       ('Red', '鲜艳红色，充满活力', 0),
       ('Blue', '深蓝色，沉稳大方', 0);

-- 插入鞋类数据
INSERT INTO shoes_type (type_name, type_remark, type_disabled)
VALUES ('Running', '跑步鞋，专为跑步设计，提供良好的缓震和支撑', 0),
       ('Basketball', '篮球鞋，专为篮球设计，提供良好的支撑和平衡', 0),
       ('Tennis', '网球鞋，专为网球设计，提供良好的支撑和平衡', 0);

-- 插入尺码数据
INSERT INTO shoes_size (size, size_remark, size_disabled)
VALUES (40, '40号尺码，适合中等尺寸的鞋子', 0),
       (41, '41号尺码，适合中等尺寸的鞋子', 0),
       (42, '42号尺码，适合中等尺寸的鞋子', 0);

-- 插入鞋子数据
INSERT INTO shoe (type_id, brand_id, color_id, serial_number, name, price, discount_price, launch_date, image_url,
                  origin, description, sales_volume, points, shoe_disabled)
VALUES
-- Nike 跑步鞋
(1, 1, 1, 'NK-RUN-001', 'Nike Air Zoom Pegasus 40 黑色', 899.00, 799.00, '2023-01-15', '/images/nike-pegasus-black.jpg',
 '越南', 'Nike经典跑步鞋，采用Zoom Air缓震技术，适合日常训练和长距离跑步', 1250, 89, 0),
(1, 1, 2, 'NK-RUN-002', 'Nike Air Zoom Pegasus 40 白色', 899.00, 799.00, '2023-01-15', '/images/nike-pegasus-white.jpg',
 '越南', 'Nike经典跑步鞋，采用Zoom Air缓震���术，轻盈透气', 980, 89, 0),
(1, 1, 3, 'NK-RUN-003', 'Nike React Infinity Run 红色', 1299.00, 1199.00, '2023-02-20', '/images/nike-react-red.jpg',
 '中国', '专为减少跑步伤害而设计，React泡棉提供柔软缓震', 756, 129, 0),

-- Nike 篮球鞋
(2, 1, 1, 'NK-BSK-001', 'Nike LeBron 21 黑色', 1899.00, 1699.00, '2023-09-15', '/images/nike-lebron-black.jpg', '中国',
 'LeBron James签名篮球鞋，提供卓越的支撑和缓震', 542, 189, 0),
(2, 1, 2, 'NK-BSK-002', 'Nike Air Jordan 1 白色', 1599.00, 1399.00, '2023-03-10', '/images/nike-jordan-white.jpg',
 '中国', '经典Air Jordan系列，复古设计与现代科技完美结合', 890, 159, 0),

-- Adidas 跑步鞋
(1, 2, 1, 'AD-RUN-001', 'Adidas Ultraboost 23 黑色', 1599.00, 1399.00, '2023-01-20',
 '/images/adidas-ultraboost-black.jpg', '德国', '采用Boost中底技术，提供卓越的能量回弹', 678, 159, 0),
(1, 2, 2, 'AD-RUN-002', 'Adidas Ultraboost 23 白色', 1599.00, 1399.00, '2023-01-20',
 '/images/adidas-ultraboost-white.jpg', '德国', '采用Boost中底技术，白色经典配色', 823, 159, 0),
(1, 2, 4, 'AD-RUN-003', 'Adidas Supernova 蓝色', 799.00, 699.00, '2023-04-15', '/images/adidas-supernova-blue.jpg',
 '越南', '入门级跑步鞋，舒适透气，性价比出色', 1156, 79, 0),

-- Adidas 篮球鞋
(2, 2, 1, 'AD-BSK-001', 'Adidas Dame 8 黑色', 1299.00, 1099.00, '2023-02-28', '/images/adidas-dame-black.jpg', '中国',
 'Damian Lillard签名篮球鞋，专为控球后卫设计', 445, 129, 0),
(2, 2, 3, 'AD-BSK-002', 'Adidas Harden Vol.7 红色', 1399.00, 1199.00, '2023-05-10', '/images/adidas-harden-red.jpg',
 '中国', 'James Harden签名鞋，适合突破和变向', 332, 139, 0),

-- Adidas 网球鞋
(3, 2, 2, 'AD-TEN-001', 'Adidas Barricade 白色', 999.00, 899.00, '2023-03-15', '/images/adidas-barricade-white.jpg',
 '德国', '专业网球鞋，提供出色的侧向支撑和耐磨性', 267, 99, 0),

-- New Balance 跑步鞋
(1, 3, 1, 'NB-RUN-001', 'New Balance Fresh Foam X 1080v12 黑色', 1299.00, 1149.00, '2023-01-10',
 '/images/nb-1080-black.jpg', '美国', 'Fresh Foam中底提供柔软舒适的脚感，适合长距离跑步', 534, 129, 0),
(1, 3, 2, 'NB-RUN-002', 'New Balance Fresh Foam X 1080v12 白色', 1299.00, 1149.00, '2023-01-10',
 '/images/nb-1080-white.jpg', '美国', 'Fresh Foam中底，白色简约设计', 456, 129, 0),
(1, 3, 4, 'NB-RUN-003', 'New Balance FuelCell Rebel v3 蓝色', 999.00, 899.00, '2023-06-20', '/images/nb-rebel-blue.jpg',
 '美国', '轻量化设计，FuelCell科技提供强劲推进力', 623, 99, 0),

-- New Balance 网球鞋
(3, 3, 2, 'NB-TEN-001', 'New Balance Fresh Foam Lav v2 白色', 899.00, 799.00, '2023-04-25', '/images/nb-lav-white.jpg',
 '美国', '专业网球鞋，Fresh Foam提供舒适缓震', 189, 89, 0),
(3, 3, 1, 'NB-TEN-002', 'New Balance 996v4 黑色', 799.00, 699.00, '2023-05-30', '/images/nb-996-black.jpg', '美国',
 '经典网球鞋款，稳定性和舒适性兼备', 234, 79, 0);

-- 为color表添加色值列
ALTER TABLE color
    ADD COLUMN color_value VARCHAR(7) COMMENT '颜色十六进制值，如#000000';

-- 更新现有颜色数据的色值
UPDATE color
SET color_value = '#000000'
WHERE color_name = 'Black';
UPDATE color
SET color_value = '#FFFFFF'
WHERE color_name = 'White';
UPDATE color
SET color_value = '#FF0000'
WHERE color_name = 'Red';
UPDATE color
SET color_value = '#0000FF'
WHERE color_name = 'Blue';

-- 插入库存数据
INSERT INTO inventory (shoe_id, size_id, inventory_number)
VALUES
-- Nike Air Zoom Pegasus 40 黑色 (shoe_id=1)
(1, 1, 45), -- 40码库存45双
(1, 2, 52), -- 41码库存52双
(1, 3, 38), -- 42码库存38双

-- Nike Air Zoom Pegasus 40 白色 (shoe_id=2)
(2, 1, 32),
(2, 2, 41),
(2, 3, 29),

-- Nike React Infinity Run 红色 (shoe_id=3)
(3, 1, 28),
(3, 2, 35),
(3, 3, 22),

-- Nike LeBron 21 黑色 (shoe_id=4)
(4, 1, 15),
(4, 2, 18),
(4, 3, 12),

-- Nike Air Jordan 1 白色 (shoe_id=5)
(5, 1, 25),
(5, 2, 30),
(5, 3, 20);


-- 数据库更新脚本：增加shoeImg表，修改shoe表结构
-- 执行此脚本前请备份数据库

-- 1. 创建shoeImg表
CREATE TABLE shoe_img
(
    img_id     INT AUTO_INCREMENT PRIMARY KEY,
    shoe_id    INT           NOT NULL,
    image_path VARCHAR(1024) NOT NULL,
    CONSTRAINT fk_shoe_img_shoe FOREIGN KEY (shoe_id) REFERENCES shoe (shoe_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '鞋子图片表';

-- 2. 创建索引
ALTER TABLE shoe_img
    ADD INDEX idx_shoe_id (shoe_id);

-- 3. 迁移现有图片数据到新表（如果shoe表中有图片数据）
INSERT INTO shoe_img (shoe_id, image_path)
SELECT shoe_id, image_url
FROM shoe
WHERE image_url IS NOT NULL
  AND image_url != '';

-- 4. 删除shoe表中的image_url字段
ALTER TABLE shoe
    DROP COLUMN image_url;

-- 验证数据
SELECT 'shoe_img表记录数：' as description, COUNT(*) as count
FROM shoe_img
UNION ALL
SELECT 'shoe表结构检查：'                 as description,
       (SELECT COUNT(*)
        FROM information_schema.COLUMNS
        WHERE table_name = 'shoe'
          AND column_name = 'image_url') as count;
