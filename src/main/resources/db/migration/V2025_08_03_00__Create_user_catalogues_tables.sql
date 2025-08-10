-- V2025_08_03_00__Create_user_catalogues_tables.sql
-- Migration to create user_catalogues table

CREATE TABLE user_catalogues (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
