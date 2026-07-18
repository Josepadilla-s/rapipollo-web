-- ============================================================
-- Script de inicializacion de la base de datos RAPIPOLLO (web)
-- Evidencia GA7-220501096-AA3-EV01
-- ============================================================

CREATE DATABASE IF NOT EXISTS rapipollo_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE rapipollo_db;

-- La tabla es creada automaticamente por Hibernate (ddl-auto=update),
-- pero se documenta aqui su estructura equivalente para referencia
-- y para quien prefiera crearla manualmente.

CREATE TABLE IF NOT EXISTS galpones (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,
    capacidad       INT NOT NULL,
    ubicacion       VARCHAR(150) NOT NULL,
    estado          VARCHAR(30)  NOT NULL,
    fecha_registro  DATE NOT NULL
);

-- Datos de ejemplo para pruebas
INSERT INTO galpones (nombre, capacidad, ubicacion, estado, fecha_registro) VALUES
    ('Galpon A', 500, 'Zona norte', 'ACTIVO', CURDATE()),
    ('Galpon B', 300, 'Zona sur', 'INACTIVO', CURDATE()),
    ('Galpon C', 700, 'Zona este', 'ACTIVO', CURDATE());
