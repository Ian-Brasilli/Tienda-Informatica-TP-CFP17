DROP DATABASE IF EXISTS tienda_informatica;

CREATE DATABASE tienda_informatica
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tienda_informatica;

CREATE TABLE usuario (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
  clave VARCHAR(100) NOT NULL,
  rol VARCHAR(20) NOT NULL DEFAULT 'vendedor',
  activo TINYINT(1) NOT NULL DEFAULT 1,
  fecha_registro DATETIME DEFAULT CURRENT_TIMESTAMP,
  apellido VARCHAR(60) NOT NULL DEFAULT '',
  documento VARCHAR(20) NOT NULL DEFAULT ''
);

CREATE TABLE auditoria (
  id INT AUTO_INCREMENT PRIMARY KEY,
  usuario VARCHAR(50) NOT NULL,
  accion VARCHAR(255) NOT NULL,
  fecha_hora DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cliente (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(60) NOT NULL,
  apellido VARCHAR(60) NOT NULL,
  documento VARCHAR(20) NOT NULL UNIQUE,
  telefono VARCHAR(30) NOT NULL DEFAULT '',
  email VARCHAR(100) NOT NULL DEFAULT '',
  domicilio VARCHAR(150) NOT NULL DEFAULT '',
  activo TINYINT(1) NOT NULL DEFAULT 1
);

CREATE TABLE producto (
  id INT AUTO_INCREMENT PRIMARY KEY,
  codigo VARCHAR(30) NOT NULL UNIQUE,
  nombre VARCHAR(100) NOT NULL,
  descripcion VARCHAR(255) NOT NULL DEFAULT '',
  precio DECIMAL(12,2) NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  activo TINYINT(1) NOT NULL DEFAULT 1
);

CREATE TABLE venta (
  id INT AUTO_INCREMENT PRIMARY KEY,
  fecha DATE NOT NULL,
  cliente_id INT NOT NULL,
  total DECIMAL(12,2) NOT NULL,
  FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

CREATE TABLE detalle_venta (
  id INT AUTO_INCREMENT PRIMARY KEY,
  venta_id INT NOT NULL,
  producto_id INT NOT NULL,
  cantidad INT NOT NULL,
  precio_unitario DECIMAL(12,2) NOT NULL,
  subtotal DECIMAL(12,2) NOT NULL,
  FOREIGN KEY (venta_id) REFERENCES venta(id),
  FOREIGN KEY (producto_id) REFERENCES producto(id)
);


INSERT INTO usuario (nombre_usuario, clave, rol, apellido, documento) VALUES 
('admin', '1234', 'admin', 'Administrador', '00000000'),
('vendedor', '1234', 'vendedor', 'Pérez', '30111222'),
('juanp', '1234', 'vendedor', 'Gómez', '28999888'),
('mariag', '1234', 'vendedor', 'Rodríguez', '35555444'),
('carlos_r', '1234', 'vendedor', 'López', '40123456');

INSERT INTO cliente (nombre, apellido, documento, telefono, email, domicilio) VALUES 
('Ana', 'Pérez', '30111222', '3511234567', 'ana@mail.com', 'Av. Colón 100'),
('Luis', 'Gómez', '28999888', '3517654321', 'luis@mail.com', 'San Martín 250'),
('María', 'Rodríguez', '35555444', '3515551234', 'maria@mail.com', 'Belgrano 45'),
('Carlos', 'López', '40123456', '3516667788', 'carlos@mail.com', 'Mitre 800'),
('Sofía', 'Martínez', '41234567', '3517778899', 'sofia@mail.com', 'Rivadavia 120'),
('Diego', 'Fernández', '38765432', '3518889900', 'diego@mail.com', '9 de Julio 500'),
('Laura', 'Sánchez', '33444555', '3519990011', 'laura@mail.com', 'Córdoba 300'),
('Pablo', 'Romero', '32555666', '3511112233', 'pablo@mail.com', 'Callao 150'),
('Valentina', 'Sosa', '42345678', '3512223344', 'valen@mail.com', 'Entre Ríos 200'),
('Andrés', 'Torres', '37654321', '3513334455', 'andres@mail.com', 'Salta 450'),
('Camila', 'Ruiz', '43456789', '3514445566', 'camila@mail.com', 'Jujuy 600'),
('Nicolás', 'Mendoza', '36543210', '3515556677', 'nico@mail.com', 'Tucumán 700'),
('Florencia', 'Ortiz', '44567890', '3516667788', 'flor@mail.com', 'Catamarca 850'),
('Gabriel', 'Vega', '35432109', '3517778899', 'gabriel@mail.com', 'La Rioja 900'),
('Luciana', 'Castro', '45678901', '3518889900', 'luciana@mail.com', 'San Juan 1000');


INSERT INTO producto (codigo, nombre, descripcion, precio, stock) VALUES 
('P001', 'Mouse USB', 'Mouse óptico 1200dpi', 8500.00, 20),
('P002', 'Teclado Mecánico', 'Teclado con switches azules', 45000.00, 10),
('P003', 'Monitor 24"', 'Monitor IPS Full HD', 180000.00, 5),
('P004', 'Notebook HP', 'Ryzen 5, 16GB RAM, 512GB SSD', 850000.00, 3),
('P005', 'Impresora Epson', 'Multifunción inalámbrica', 120000.00, 8),
('P006', 'Parlantes Logitech', 'Sonido envolvente 2.1', 25000.00, 15),
('P007', 'Webcam Full HD', 'Cámara con micrófono integrado', 32000.00, 12),
('P008', 'Disco SSD 1TB', 'Samsung 980 Pro NVMe', 150000.00, 7),
('P009', 'Memoria RAM 8GB', 'DDR4 3200MHz', 35000.00, 20),
('P010', 'Auriculares Gamer', 'HyperX Cloud Stinger', 65000.00, 10),
('P011', 'Tablet Lenovo', 'Pantalla 10.1" Android', 200000.00, 4),
('P012', 'Router TP-Link', 'Wi-Fi 6 Doble Banda', 45000.00, 6),
('P013', 'Gabinete Gamer', 'Con luces RGB y 3 coolers', 55000.00, 9),
('P014', 'Fuente 750W', '80 Plus Bronze', 70000.00, 11),
('P015', 'Motherboard B550', 'Soporte Ryzen AM4', 110000.00, 5),
('P016', 'Procesador Ryzen 5', '5600X 6 núcleos', 250000.00, 6),
('P017', 'Placa de Video RTX 3060', '12GB GDDR6', 450000.00, 2),
('P018', 'Mousepad XL', 'Tela microfibra', 7500.00, 30),
('P019', 'Hub USB 4 puertos', 'USB 3.0', 12000.00, 25),
('P020', 'Cable HDMI 2m', '4K Alta velocidad', 5000.00, 40);

INSERT INTO venta (fecha, cliente_id, total) VALUES ('2026-11-01', 1, 53500.00);
INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES 
(1, 1, 1, 8500.00, 8500.00),
(1, 2, 1, 45000.00, 45000.00);

INSERT INTO venta (fecha, cliente_id, total) VALUES ('2026-11-02', 2, 180000.00);
INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES 
(2, 3, 1, 180000.00, 180000.00);

INSERT INTO venta (fecha, cliente_id, total) VALUES ('2026-11-03', 3, 135000.00);
INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES 
(3, 6, 1, 25000.00, 25000.00),
(3, 10, 1, 65000.00, 65000.00),
(3, 12, 1, 45000.00, 45000.00);

INSERT INTO venta (fecha, cliente_id, total) VALUES ('2026-11-04', 4, 42000.00);
INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES 
(4, 7, 1, 32000.00, 32000.00),
(4, 19, 1, 10000.00, 10000.00); 

INSERT INTO venta (fecha, cliente_id, total) VALUES ('2026-11-05', 5, 300000.00);
INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES 
(5, 8, 2, 150000.00, 300000.00);

INSERT INTO auditoria (usuario, accion) VALUES 
('admin', 'Inició sesión en el sistema'),
('admin', 'Alta cliente: Ana Pérez'),
('admin', 'Alta producto: Mouse USB'),
('vendedor', 'Inició sesión en el sistema'),
('vendedor', 'Venta registrada. Total: $53500.0'),
('admin', 'Cerró sesión en el sistema');