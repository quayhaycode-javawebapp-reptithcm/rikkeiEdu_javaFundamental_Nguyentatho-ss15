INSERT INTO orders(user_id, product_name, total_price, status, created_at)
VALUES
    (1, 'Laptop', 1500, 'PROCESSING', NOW()),

    (1, 'Mouse', 50, 'DELIVERED', NOW()),

    (1, 'Keyboard', 100, 'CANCELLED', NOW()),

    (1, 'Monitor', 500, 'PROCESSING', NOW()),

    (1, 'Phone', 1200, 'DELIVERED', NOW()),

    (1, 'Tablet', 700, 'PROCESSING', NOW()),

    (1, 'Camera', 900, 'DELIVERED', NOW()),

    (1, 'Headphone', 200, 'PROCESSING', NOW()),

    (1, 'Speaker', 300, 'DELIVERED', NOW()),

    (1, 'SSD', 250, 'PROCESSING', NOW());