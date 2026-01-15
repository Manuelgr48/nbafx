CREATE DATABASE IF NOT EXISTS nbafx;
USE nbafx;

CREATE TABLE IF NOT EXISTS usuarios (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- En producción, usar hash!
    rol VARCHAR(20) NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- Usuario de prueba inicial
INSERT INTO usuarios (nombre, password, rol) VALUES ('admin', 'admin123', 'ADMIN');