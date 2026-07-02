CREATE DATABASE food_delivery;
USE food_delivery;
CREATE TABLE food_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL
);
INSERT INTO food_items (name, price) VALUES
('Burger', 120),
('Pizza', 250),
('Momos', 80),
('Coke', 40),
('Fries', 60),
('Pasta', 180);

CREATE TABLE orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100),
    order_details TEXT,
    total_amount DOUBLE
);

SELECT * FROM orders;