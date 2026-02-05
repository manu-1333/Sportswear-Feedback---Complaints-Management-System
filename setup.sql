-- Database creation script for Sports Wear Feedback Management System
CREATE DATABASE IF NOT EXISTS sport_db;
USE sport_db;

-- The tables will be automatically created by Spring Boot (Hibernate) 
-- thanks to the 'spring.jpa.hibernate.ddl-auto=update' property.
-- However, if you wish to see the schema, it follows this structure:

-- Categories Table
-- CREATE TABLE categories (
--     category_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     category_name VARCHAR(255)
-- );

-- Products Table
-- CREATE TABLE products (
--     product_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     product_name VARCHAR(255),
--     description TEXT,
--     price DOUBLE,
--     stock_quantity INT,
--     img_url VARCHAR(255),
--     category_id BIGINT,
--     FOREIGN KEY (category_id) REFERENCES categories(category_id)
-- );

-- Users Table
-- CREATE TABLE users (
--     user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     username VARCHAR(255),
--     email VARCHAR(255)
-- );

-- Feedback Table
-- CREATE TABLE feedback (
--     feedback_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     rating INT,
--     comment TEXT,
--     user_id BIGINT,
--     product_id BIGINT,
--     FOREIGN KEY (user_id) REFERENCES users(user_id),
--     FOREIGN KEY (product_id) REFERENCES products(product_id)
-- );

-- Complaints Table
-- CREATE TABLE complaints (
--     complaint_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     issue_type VARCHAR(255),
--     description TEXT,
--     user_id BIGINT,
--     product_id BIGINT,
--     FOREIGN KEY (user_id) REFERENCES users(user_id),
--     FOREIGN KEY (product_id) REFERENCES products(product_id)
-- );

-- Suppliers Table
-- CREATE TABLE suppliers (
--     supplier_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     supplier_name VARCHAR(255),
--     contact_number VARCHAR(255),
--     email VARCHAR(255),
--     address TEXT
-- );

-- Purchase Orders Table
-- CREATE TABLE purchase_orders (
--     purchase_order_id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     order_number VARCHAR(255),
--     order_date DATETIME,
--     status VARCHAR(255),
--     supplier_id BIGINT,
--     FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
-- );
