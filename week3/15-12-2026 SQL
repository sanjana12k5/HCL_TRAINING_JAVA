-- CREATE DATABASE food_del_db

-- USE food_del_db

-- CREATE TABLE customers (

-- customer_id INT AUTO_INCREMENT PRIMARY KEY,
-- cusotmer_name VARCHAR(100) NOT NULL,
-- phone VARCHAR(15) NOT NULL,
-- city VARCHAR(50) NOT NULL


-- );

-- CREATE TABLE menu_items(
-- item_id INT AUTO_INCREMENT PRIMARY KEY,
-- restaurant_id INT NOT NULL,
-- item_name VARCHAR(100) NOT NULL,
-- price DECIMAL(10,2) NOT NULL


-- );

-- CREATE TABLE restaurants(

-- restaurant_id INT AUTO_INCREMENT PRIMARY KEY,
-- RESTURANT_NAME VARCHAR(100) NOT NULL,
-- city VARCHAR(50) NOT NULL

-- )

-- CREATE TABLE orders(
-- order_id INT AUTO_INCREMENT PRIMARY KEY,
-- customer_id INT NOT NULL,
-- restaurant_id INT NOT NULL,
-- order_date DATE NOT NULL,
-- status VARCHAR(30) NOT NULL,
-- total_amount DECIMAL(10,2) NOT NULL,

-- CONSTRAINT fk_orders_customer
-- FOREIGN KEY (customer_id)
-- REFERENCES customers(customer_id),

-- CONSTRAINT fk_orders_restaurant
-- FOREIGN KEY (restaurant_id)
-- REFERENCES restaurants(restaurant_id)

-- );

-- CREATE TABLE order_items (

-- order_id INT NOT NULL,
-- item_id INT NOT NULL,
-- qunatity INT NOT NULL,

-- PRIMARY KEY(order_id,item_id),

-- CONSTRAINT fk_orderitems_order
-- FOREIGN KEY (order_id)
-- REFERENCES orders(order_id),

-- CONSTRAINT fk_orderotems_item
-- FOREIGN KEY (item_id)
-- REFERENCES menu_items(item_id)


-- );


-- CREATE TABLE payments(

-- payement_id INT AUTO_INCREMENT PRIMARY KEY,
-- order_id INT NOT NULL UNIQUE,
-- payment_method VARCHAR(40) NOT NULL,
-- payment_status VARCHAR(40) NOT NULL,
-- amount DECIMAL(10,2) NOT NULL,


-- CONSTRAINT fk_payments_order
-- FOREIGN KEY (order_id)
-- REFERENCES orders(order_id)

-- );