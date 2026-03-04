--liquibase formatted sql
--changeset biju:1

CREATE TABLE IF NOT EXISTS user_detail(
    id BIGFENT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone_number VARCHAR(10) NOT NULL,
    password VARCHAR(100) NOT NULL,
    date_of_birth TIMESTAMP NOT NULL,
    gender VARCHAR(50) NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE
);
