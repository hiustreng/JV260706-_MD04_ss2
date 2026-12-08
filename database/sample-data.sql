\connect user_db
CREATE TABLE IF NOT EXISTS users (id BIGSERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, email VARCHAR(255) NOT NULL UNIQUE);
INSERT INTO users(name,email) VALUES ('Nguyen An','an@example.com') ON CONFLICT DO NOTHING;
\connect inventory_db
CREATE TABLE IF NOT EXISTS products (id BIGSERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, quantity INTEGER NOT NULL);
INSERT INTO products(name,quantity) VALUES ('Keyboard',25);
\connect order_db
CREATE TABLE IF NOT EXISTS orders (id BIGSERIAL PRIMARY KEY, customer_name VARCHAR(255) NOT NULL, total_amount NUMERIC(12,2) NOT NULL);
INSERT INTO orders(customer_name,total_amount) VALUES ('Nguyen An',125000.00);
\connect product_db
CREATE TABLE IF NOT EXISTS products (id BIGSERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, sku VARCHAR(255) NOT NULL UNIQUE, import_price NUMERIC(12,2) NOT NULL, sell_price NUMERIC(12,2) NOT NULL, stock_quantity INTEGER NOT NULL, updated_at TIMESTAMPTZ NOT NULL);
INSERT INTO products(name,sku,import_price,sell_price,stock_quantity,updated_at) VALUES ('Wireless Mouse','MOUSE-001',150000,220000,40,NOW());
