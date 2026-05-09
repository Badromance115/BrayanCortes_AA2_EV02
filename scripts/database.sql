CREATE DATABASE IF NOT EXISTS evidencia_java
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE evidencia_java;

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    correo VARCHAR(120) NOT NULL UNIQUE,
    telefono VARCHAR(30) NOT NULL,
    direccion VARCHAR(160) NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT IGNORE INTO clientes (nombre, correo, telefono, direccion)
VALUES
('Ana Gomez', 'ana.gomez@example.com', '3001112233', 'Calle 10 # 5-20'),
('Carlos Perez', 'carlos.perez@example.com', '3012223344', 'Carrera 7 # 15-30');

CREATE USER IF NOT EXISTS 'java_user'@'localhost' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON evidencia_java.* TO 'java_user'@'localhost';
FLUSH PRIVILEGES;
