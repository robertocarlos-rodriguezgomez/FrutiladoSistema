CREATE DATABASE IF NOT EXISTS frutilado_db;

USE frutilado_db;

CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre_categoria VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre_producto VARCHAR(100) NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    id_categoria INT NOT NULL,
    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

INSERT INTO categoria (nombre_categoria)
SELECT 'Helados'
WHERE NOT EXISTS (
    SELECT 1 FROM categoria WHERE nombre_categoria = 'Helados'
);

INSERT INTO categoria (nombre_categoria)
SELECT 'Bebidas'
WHERE NOT EXISTS (
    SELECT 1 FROM categoria WHERE nombre_categoria = 'Bebidas'
);

INSERT INTO producto (nombre_producto, precio_unitario, id_categoria)
SELECT 'Malteada de vainilla', 7500.00, 2
WHERE NOT EXISTS (
    SELECT 1 FROM producto WHERE nombre_producto = 'Malteada de vainilla'
);
