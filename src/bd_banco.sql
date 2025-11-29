DROP DATABASE IF EXISTS bd_banco;
CREATE DATABASE bd_banco;
USE bd_banco;

-- ==========================================
--   TABLA: administrador
-- ==========================================

DROP TABLE IF EXISTS administrador;

CREATE TABLE administrador (
    cedula VARCHAR(20) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    contrasenia VARCHAR(100) NOT NULL
);

-- ==========================================
--   TABLA: cliente
-- ==========================================

DROP TABLE IF EXISTS cliente;

CREATE TABLE cliente (
    cedula VARCHAR(20) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    sexo VARCHAR(20),
    correo VARCHAR(100) NOT NULL UNIQUE,
    profesion VARCHAR(100),
    direccion VARCHAR(200),
    contrasenia VARCHAR(100) NOT NULL
);

-- ==========================================
--   TABLA: cuenta
-- ==========================================

DROP TABLE IF EXISTS cuenta;

CREATE TABLE cuenta (
    numero_cuenta VARCHAR(20) PRIMARY KEY,
    saldo DOUBLE NOT NULL,
    activa TINYINT(1) NOT NULL,
    tipo VARCHAR(20) NOT NULL,  -- AHORRO, DEBITO, CREDITO
    porcentaje_interes DOUBLE,
    limite_credito DOUBLE,
    tipo_credito VARCHAR(50),
    cedula_cliente VARCHAR(20),

    CONSTRAINT fk_cuenta_cliente
        FOREIGN KEY (cedula_cliente)
        REFERENCES cliente(cedula)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);