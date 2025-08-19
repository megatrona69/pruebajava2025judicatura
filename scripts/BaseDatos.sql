-- Creación de la base de datos para clientes 
CREATE DATABASE IF NOT EXISTS client_db; 
USE client_db; 
 
CREATE TABLE persona ( 
    id BIGINT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(255), 
    genero VARCHAR(50), 
    edad INT, 
    identificacion VARCHAR(255), 
    direccion VARCHAR(255), 
    telefono VARCHAR(50) 
); 
 
CREATE TABLE cliente ( 
    id BIGINT PRIMARY KEY, 
    cliente_id VARCHAR(255) UNIQUE, 
    contrasena VARCHAR(255), 
    estado BOOLEAN, 
    FOREIGN KEY (id) REFERENCES persona(id) 
); 
 
-- Datos iniciales para clientes 
INSERT INTO persona (nombre, genero, edad, identificacion, direccion, telefono) 
VALUES 
('Jose Lema', 'Masculino', 35, '1234567890', 'Otavalo sn y principal', '098254785'), 
('Marianela Montalvo', 'Femenino', 28, '0987654321', 'Amazonas y NNUU', '097548965'), 
('Juan Osorio', 'Masculino', 40, '5678901234', '13 junio y Equinoccial', '098874587'); 
 
INSERT INTO cliente (id, cliente_id, contrasena, estado) 
VALUES 
(1, 'JL001', '1234', true), 
(2, 'MM002', '5678', true), 
(3, 'JO003', '1245', true); 
 
-- Creación de la base de datos para cuentas 
CREATE DATABASE IF NOT EXISTS account_db; 
USE account_db; 
 
CREATE TABLE cuenta ( 
    id BIGINT AUTO_INCREMENT PRIMARY KEY, 
    numero_cuenta VARCHAR(255) UNIQUE, 
    tipo VARCHAR(50), 
    saldo_inicial DECIMAL(19,2), 
    estado BOOLEAN, 
    cliente_id VARCHAR(255) 
); 
 
CREATE TABLE movimiento ( 
    id BIGINT AUTO_INCREMENT PRIMARY KEY, 
    fecha DATE, 
    tipo_movimiento VARCHAR(50), 
    valor DECIMAL(19,2), 
    saldo DECIMAL(19,2), 
    cuenta_id BIGINT, 
    FOREIGN KEY (cuenta_id) REFERENCES cuenta(id) 
); 
 
-- Datos iniciales para cuentas 
INSERT INTO cuenta (numero_cuenta, tipo, saldo_inicial, estado, cliente_id) 
VALUES 
('478758', 'Ahorro', 2000, true, 'JL001'), 
('225487', 'Corriente', 100, true, 'MM002'), 
('495878', 'Ahorros', 0, true, 'JO003'), 
('496825', 'Ahorros', 540, true, 'MM002'), 
('585545', 'Corriente', 1000, true, 'JL001'); 
