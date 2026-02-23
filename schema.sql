-- Création de la base de données
CREATE DATABASE IF NOT EXISTS user_db;
USE user_db;

-- Création de la table users
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Insertion d'un utilisateur administrateur par défaut (mot de passe: admin123)
-- Note: Le mot de passe est haché avec BCrypt
INSERT INTO users (name, email, password, role) 
VALUES ('Admin', 'admin@school.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu', 'ROLE_ADMIN');
