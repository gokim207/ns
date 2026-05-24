INSERT INTO users (email, password, name, role, created_at, updated_at)
VALUES ('test@test.com',
        '$2a$10$7EqJtq98hPqEX7fNZaFWoO9tKXQQJOxqkwzV3mJQHpKJjJQHpKJjJ',
        '테스트유저',
        'ROLE_USER',
        NOW(), NOW());

-- 영양제
INSERT INTO supplement (user_id, name, manufacturer, stock_quantity, dose_per_intake, alert_threshold, created_at, updated_at)
VALUES (1, '비타민C', '종근당', 60, 1, 7, NOW(), NOW()),
       (1, '오메가3', '뉴트리코어', 90, 2, 14, NOW(), NOW()),
       (1, '마그네슘', '나우푸드', 30, 1, 7, NOW(), NOW());

-- 복용 일정
INSERT INTO intake_schedule (supplement_id, slot, created_at)
VALUES (1, 'MORNING', NOW()),
       (1, 'EVENING', NOW()),
       (2, 'MORNING', NOW()),
       (3, 'EVENING', NOW());