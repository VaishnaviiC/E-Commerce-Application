CREATE DATABASE ecommerce_db;

USE ecommerce_db;

CREATE TABLE users(
	id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone_number VARCHAR(10) NOT NULL,
    address_1 VARCHAR(30) NOT NULL,
    address_2 VARCHAR(30) NOT NULL,
    country VARCHAR(255) NOT NULL,
    state VARCHAR(255) NOT NULL,
	city VARCHAR(255) NOT NULL,
    pincode VARCHAR(6) NOT NULL,
    username VARCHAR(20) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

ALTER TABLE users ADD CONSTRAINT unique_phone_number UNIQUE (phone_number);
ALTER TABLE users ADD CONSTRAINT unique_password UNIQUE (password);


CREATE TABLE products(
	id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    image_url VARCHAR(255)
);

ALTER TABLE products 
ADD COLUMN category VARCHAR(255) DEFAULT 'Uncategorized' AFTER name;

INSERT INTO products (id, name, category, description, price, image_url) VALUES
(1, 'Professional Pinstripe Blazer', 'Activewear', 'Best Style', 109.99, 'https://websitedemos.net/clothing-store-02/wp-content/uploads/sites/1447/2024/03/img-02-a.jpg'),
(2, 'Relaxed Fit Joggers', 'Work & Office', 'Easy to wear', 250.01, 'https://websitedemos.net/clothing-store-02/wp-content/uploads/sites/1447/2024/03/img-07-a.jpg'),
(3, 'Power Suit Ensemble', 'Casual', 'Easy to wear', 224.95, 'https://websitedemos.net/clothing-store-02/wp-content/uploads/sites/1447/2024/03/img-01-a.jpg'),
(4, 'Weekend Wanderlust Wardrobe', 'Activewear', 'Best clothing quality', 119.95, 'https://websitedemos.net/clothing-store-02/wp-content/uploads/sites/1447/2024/03/img-03-a.jpg'),
(6, 'Men’s Green Running', 'Footwear', 'Good', 68.05, 'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-007.jpg'),
(7, 'Men’s Moonstone Sneaker', 'Footwear', 'Comfortable', 74.90, 'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-018.jpg'),
(8, 'Men’s Earth-Tone Sneaker', 'Footwear', 'Good quality', 740.90, 'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-017.jpg'),
(9, 'Hp Laptop', 'Electronics', 'High-performance laptop', 1200.00, 'https://img.freepik.com/premium-photo/laptop-computer-grey-shelf-vertical-background_118047-14427.jpg'),
(15, 'Women’s Candy City Run', 'Sneakers', 'Comfy', 4000.00, 'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-014-600x600.jpg');

INSERT INTO products (id, name, category, description, price, image_url) VALUES 
(16, 'Men Classic Mint', 'Shoes','Comfortable and easy', 5000.00 ,'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-020-600x600.jpg'),
(17, 'Red Running', 'Shoes', 'Affordable', 1000.00, 'https://websitedemos.net/recycled-shoe-store-04/wp-content/uploads/sites/983/2021/11/recycled-shoe-product-image-006-600x600.jpg');

CREATE TABLE carts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

ALTER TABLE carts
ADD COLUMN total_price DECIMAL(10, 2) NOT NULL DEFAULT 0.00;

ALTER TABLE carts DROP COLUMN created_at;
ALTER TABLE carts DROP COLUMN updated_at;

CREATE TABLE cart_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cart_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity <= 5),
    FOREIGN KEY (cart_id) REFERENCES carts(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

ALTER TABLE cart_items
ADD COLUMN total_price DECIMAL(10, 2) NOT NULL DEFAULT 0.00;

CREATE TABLE orders(
	id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    order_status VARCHAR(50),
    total_amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY(user_id) REFERENCES users(id)
);

CREATE TABLE order_items(
	id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
	price_at_purchase DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);
