CREATE TABLE products (
    author VARCHAR(150) NOT NULL,
    title VARCHAR(150) NOT NULL,
    id VARCHAR(100) NOT NULL UNIQUE,
    sale_price DECIMAL(19, 2) NOT NULL,
    is_deleted BOOLEAN NOT NULL,
    status VARCHAR(30) NOT NULL
);
