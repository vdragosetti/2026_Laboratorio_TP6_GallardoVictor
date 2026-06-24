-- 1. Primero carga los barrios (con IDs generados automaticamente)
INSERT INTO barrios (nombre) VALUES ('Evita');
INSERT INTO barrios (nombre) VALUES ('Belgrano');
INSERT INTO barrios (nombre) VALUES ('San Benito');
INSERT INTO barrios (nombre) VALUES ('499 Viviendas');

-- 2. carga de viviendas de prueba asociadas a esos barrios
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
