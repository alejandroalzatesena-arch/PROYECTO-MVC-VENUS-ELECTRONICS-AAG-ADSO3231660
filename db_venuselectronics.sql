-- ============================================================
--  VenusElectronics - Script de base de datos

-- ============================================================

CREATE DATABASE IF NOT EXISTS db_venuselectronics3
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE db_venuselectronics3;

-- ─────────────────────────────────────────
-- USUARIOS DEL SISTEMA
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS usuarios (
    id         INT          NOT NULL AUTO_INCREMENT,
    usuario    VARCHAR(40)  NOT NULL UNIQUE,
    clave_hash VARCHAR(64)  NOT NULL COMMENT 'SHA-256 de la contrasena',
    rol        ENUM('ADMIN','VENDEDOR') NOT NULL DEFAULT 'VENDEDOR',
    nombre     VARCHAR(100) NOT NULL,
    activo     TINYINT(1)   NOT NULL DEFAULT 1,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- ─────────────────────────────────────────
-- CLIENTES  (incluye cedula para busqueda rapida)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS clientes (
    id         INT          NOT NULL AUTO_INCREMENT,
    cedula     VARCHAR(20)  NOT NULL UNIQUE COMMENT 'Numero de cedula',
    nombre     VARCHAR(80)  NOT NULL,
    apellido   VARCHAR(80)  NOT NULL,
    edad       INT          NOT NULL,
    telefono   VARCHAR(20)  NOT NULL,
    tipo       CHAR(1)      NULL     COMMENT 'A=40%  B=20%  C=10%  NULL=sin descuento',
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT chk_tipo CHECK (tipo IN ('A','B','C') OR tipo IS NULL)
);

-- ─────────────────────────────────────────
-- PRODUCTOS (con control de stock)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS productos (
    id          INT           NOT NULL AUTO_INCREMENT,
    nombre      VARCHAR(120)  NOT NULL,
    valor_unit  DECIMAL(12,2) NOT NULL,
    stock       INT           NOT NULL DEFAULT 0,
    created_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- ─────────────────────────────────────────
-- VENTAS (vinculada a cliente y producto)
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS ventas (
    id              INT           NOT NULL AUTO_INCREMENT,
    cliente_id      INT           NOT NULL,
    producto_id     INT           NULL     COMMENT 'NULL si se escribio manualmente o el producto fue eliminado',
    producto_nombre VARCHAR(120)  NOT NULL,
    valor_unitario  DECIMAL(12,2) NOT NULL,
    cantidad        INT           NOT NULL,
    subtotal        DECIMAL(12,2) NOT NULL,
    descuento_pct   DECIMAL(5,2)  NOT NULL DEFAULT 0.00,
    descuento_valor DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    total_real      DECIMAL(12,2) NOT NULL,
    fecha           TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_venta_cliente  FOREIGN KEY (cliente_id)
        REFERENCES clientes (id) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_venta_producto FOREIGN KEY (producto_id)
        REFERENCES productos (id) ON DELETE SET NULL ON UPDATE CASCADE
);

-- ─────────────────────────────────────────
-- PROVEEDORES
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS proveedores (
    id          INT          NOT NULL AUTO_INCREMENT,
    nombre      VARCHAR(120) NOT NULL,
    contacto    VARCHAR(100) NOT NULL,
    telefono    VARCHAR(20)  NOT NULL,
    email       VARCHAR(100) NOT NULL,
    direccion   VARCHAR(200) NOT NULL,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- ─────────────────────────────────────────
-- GARANTIAS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS garantias (
    id              INT          NOT NULL AUTO_INCREMENT,
    venta_id        INT          NOT NULL,
    producto_nombre VARCHAR(120) NOT NULL,
    fecha_inicio    DATE         NOT NULL,
    fecha_fin       DATE         NOT NULL,
    meses           INT          NOT NULL,
    descripcion     TEXT         NULL,
    estado          ENUM('ACTIVA','VENCIDA','RECLAMADA') NOT NULL DEFAULT 'ACTIVA',
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_garantia_venta FOREIGN KEY (venta_id)
        REFERENCES ventas (id) ON DELETE RESTRICT ON UPDATE CASCADE
);

-- ─────────────────────────────────────────
-- EMPLEADOS
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS empleados (
    id         INT           NOT NULL AUTO_INCREMENT,
    nombre     VARCHAR(80)   NOT NULL,
    apellido   VARCHAR(80)   NOT NULL,
    cargo      VARCHAR(80)   NOT NULL,
    telefono   VARCHAR(20)   NOT NULL,
    email      VARCHAR(100)  NOT NULL,
    salario    DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- ─────────────────────────────────────────
-- DEVOLUCIONES
-- ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS devoluciones (
    id              INT           NOT NULL AUTO_INCREMENT,
    venta_id        INT           NOT NULL,
    producto_nombre VARCHAR(120)  NOT NULL,
    motivo          TEXT          NOT NULL,
    valor_devuelto  DECIMAL(12,2) NOT NULL,
    estado          ENUM('PENDIENTE','APROBADA','RECHAZADA') NOT NULL DEFAULT 'PENDIENTE',
    fecha           TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_devolucion_venta FOREIGN KEY (venta_id)
        REFERENCES ventas (id) ON DELETE RESTRICT ON UPDATE CASCADE
);

-- ─────────────────────────────────────────
-- DATOS DE EJEMPLO
-- ─────────────────────────────────────────

-- Usuarios del sistema
-- Credenciales: admin / admin123   y   vendedor / venus2025
-- (Hashes SHA-256 generados con Java MessageDigest)
INSERT INTO usuarios (usuario, clave_hash, rol, nombre) VALUES
    ('admin',    '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN',    'Administrador Venus'),
    ('vendedor', '8b6808d3a1117eb5fd524c998226540a8d9354da0cf0226e70f383c92931d14b', 'VENDEDOR', 'Vendedor General');

-- Productos con stock inicial
INSERT INTO productos (nombre, valor_unit, stock) VALUES
    ('Smart TV 55"',                 1899900, 10),
    ('Lavadora 18kg',                1250000,  8),
    ('Nevera No Frost',              2100000,  5),
    ('Microondas 28L',                320000, 15),
    ('Aire Acondicionado 12000 BTU', 1680000,  6);

-- Proveedores
INSERT INTO proveedores (nombre, contacto, telefono, email, direccion) VALUES
    ('Samsung Colombia', 'Carlos Reyes',  '6017001234', 'creyes@samsung.com.co',   'Cra 7 #71-21, Bogota'),
    ('LG Electronics',   'Ana Martinez',  '6014005678', 'amartinez@lg.com',        'Av El Dorado #68B-61, Bogota'),
    ('Whirlpool S.A.',   'Pedro Gomez',   '6013009012', 'pgomez@whirlpool.com.co', 'Cll 100 #8A-55, Bogota');

-- Empleados
INSERT INTO empleados (nombre, apellido, cargo, telefono, email, salario) VALUES
    ('Maria',  'Lopez',   'Vendedor',       '3001112233', 'mlopez@venus.com',   2200000),
    ('Jorge',  'Herrera', 'Jefe de Bodega', '3004445566', 'jherrera@venus.com', 2800000),
    ('Lucia',  'Castro',  'Administrador',  '3007778899', 'lcastro@venus.com',  4500000);

-- Clientes de ejemplo
INSERT INTO clientes (cedula, nombre, apellido, edad, telefono, tipo) VALUES
    ('1010101010', 'Laura',   'Gomez',    28, '3101234567', 'A'),
    ('2020202020', 'Andres',  'Ramirez',  35, '3209876543', 'B'),
    ('3030303030', 'Camila',  'Torres',   22, '3154567890', NULL);
