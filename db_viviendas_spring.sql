-- =====================================================================
-- SCRIPT DE CREACIÓN Y CARGA INICIAL DE LA BASE DE DATOS (TP6)
-- Asignatura: Laboratorio de Computación
-- Alumno: Gallardo Dragosetti, Víctor Andres
-- =====================================================================

--  Creación del esquema si no existe y selección del mismo
CREATE DATABASE IF NOT EXISTS db_viviendas_spring;
USE db_viviendas_spring;

--  Desactivación temporal de restricciones de clave foránea para limpieza segura
SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS viviendas;
DROP TABLE IF EXISTS barrios;
SET FOREIGN_KEY_CHECKS = 1;

--  Creación de la estructura de tablas
CREATE TABLE barrios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL
);

CREATE TABLE viviendas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    calle VARCHAR(50) NOT NULL,
    nro INT NOT NULL,
    titular VARCHAR(40) NOT NULL,
    habitantes INT NOT NULL,
    barrio_id BIGINT,
    FOREIGN KEY (barrio_id) REFERENCES barrios(id)
);

--  Inserción de datos iniciales en la tabla barrios
INSERT INTO barrios (id, nombre) VALUES (1, 'Centro');
INSERT INTO barrios (id, nombre) VALUES (2, 'Belgrano');
INSERT INTO barrios (id, nombre) VALUES (3, 'El Trencito');
INSERT INTO barrios (id, nombre) VALUES (4, '499 Viviendas');

-- 5. Inserción de registros de prueba en la tabla viviendas
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Alberdi', 450, 'Victor Gallardo', 3, 1);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Kirchner', 1240, 'Juan Perez', 5, 2);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Santa Fe', 890, 'Jesus Rodriguez', 2, 3);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Cordoba', 100, 'Hernan Blanco', 2, 4);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('San Martin', 500, 'Roberto Gomez', 4, 3);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('El cano', 600, 'Maria Blanca', 1, 1);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Chile', 150, 'Pedro Diaz', 2, 2);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Funes', 200, 'Norma Robles', 5, 3);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Alberdi', 120, 'Cristian Gomez', 2, 1);
INSERT INTO viviendas (calle, nro, titular, habitantes, barrio_id) VALUES ('Zapiola', 900, 'Vanesa Gallardo', 3, 3);