-- Eliminar la base de datos si existe
DROP DATABASE IF EXISTS springboot_practica;

-- Crear la base de datos
CREATE DATABASE springboot_practica
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

-- Usar la base de datos
USE springboot_practica;

-- ===========================
-- TABLA users
-- ===========================
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    user_password VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_access DATETIME DEFAULT NULL
);

-- ===========================
-- TABLA policies
-- ===========================
CREATE TABLE policies (
    policy_number INT AUTO_INCREMENT PRIMARY KEY,
    policy_type VARCHAR(40) NOT NULL,
    premium DECIMAL(6,2) NOT NULL CHECK (premium >= 0),
    user_id INT NOT NULL,
    CONSTRAINT fk_policy_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE
);