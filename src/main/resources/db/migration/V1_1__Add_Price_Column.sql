-- Add price column to products table
ALTER TABLE products ADD COLUMN price DECIMAL(10,2) DEFAULT NULL COMMENT '商品价格';