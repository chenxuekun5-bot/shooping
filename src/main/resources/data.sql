-- Admin user (password: admin)
INSERT INTO users (username, password, email, role) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@shooping.com', 'ROLE_ADMIN');

-- Sample products
INSERT INTO products (name, description, price, image_url, category, stock, created_at) VALUES
('iPhone 15 Pro Max', '苹果最新旗舰手机，A17 Pro芯片，钛金属设计，4800万像素主摄', 9999.00, 'https://placehold.co/400x300/007aff/ffffff?text=iPhone+15', '手机数码', 50, NOW()),
('MacBook Air M3', '搭载M3芯片的轻薄笔记本，15.3英寸Liquid Retina显示屏，18小时续航', 8999.00, 'https://placehold.co/400x300/000000/ffffff?text=MacBook+Air', '电脑办公', 30, NOW()),
('Sony WH-1000XM5', '索尼旗舰降噪耳机，30小时续航，高解析度音频', 2499.00, 'https://placehold.co/400x300/333333/ffffff?text=Sony+WH', '影音娱乐', 100, NOW()),
('Nike Air Jordan 1', '经典复刻篮球鞋，Air缓震技术，时尚百搭', 1299.00, 'https://placehold.co/400x300/dc3545/ffffff?text=Air+Jordan', '运动鞋服', 80, NOW()),
('戴森V15吸尘器', '激光探测微尘，LCD屏幕实时显示，60分钟续航', 4999.00, 'https://placehold.co/400x300/6f42c1/ffffff?text=Dyson+V15', '生活家电', 25, NOW()),
('LEGO 兰博基尼', '科技系列旗舰，3696颗粒，1:8比例 replica', 2999.00, 'https://placehold.co/400x300/ffc107/000000?text=LEGO+Lambo', '玩具乐器', 15, NOW()),
('SK-II 神仙水', '护肤精华露230ml，PITERA精华，改善肤质', 1590.00, 'https://placehold.co/400x300/ff69b4/ffffff?text=SK-II', '美妆个护', 200, NOW()),
('三只松鼠坚果礼盒', '每日坚果大礼包，30袋独立包装，多种坚果混合', 139.00, 'https://placehold.co/400x300/28a745/ffffff?text=Nuts', '食品生鲜', 500, NOW()),
('小米智能手表S3', '1.43英寸AMOLED屏幕，150+运动模式，eSIM独立通话', 999.00, 'https://placehold.co/400x300/ff6900/ffffff?text=Xiaomi+S3', '手机数码', 60, NOW()),
('iPad Pro M4', 'M4芯片，11英寸Ultra Retina XDR显示屏，支持Apple Pencil Pro', 6799.00, 'https://placehold.co/400x300/5856d6/ffffff?text=iPad+Pro', '电脑办公', 40, NOW()),
('茅台 飞天53度', '贵州茅台酒 飞天53度 500ml 酱香型白酒', 2999.00, 'https://placehold.co/400x300/c62828/ffffff?text=茅台', '食品生鲜', 10, NOW()),
('华为MateBook X Pro', '14.2英寸OLED原色屏，酷睿Ultra9，980g超轻薄机身', 8999.00, 'https://placehold.co/400x300/cf0a2c/ffffff?text=MateBook', '电脑办公', 35, NOW());
