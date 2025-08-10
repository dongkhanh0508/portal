-- V2025_08_03_02__Add_age_to_users.sql
-- Migration to add age column to users table

ALTER TABLE users 
ADD COLUMN age INTEGER;

-- Add a comment to the new column
COMMENT ON COLUMN users.age IS 'User age in years';

-- Add a check constraint to ensure age is reasonable (optional)
ALTER TABLE users 
ADD CONSTRAINT chk_users_age CHECK (age >= 0 AND age <= 150); 