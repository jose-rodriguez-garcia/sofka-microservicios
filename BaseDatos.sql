-- BaseDatos.sql
-- Esquema relacional para los dos microservicios (clientesdb y cuentasdb)

-- Ejecutar en el contenedor postgres, creando bases y tablas mínimas
-- Nota: docker-compose levanta ambas dbs.

-- Crear base cuentasdb si no existe
-- En Postgres, la creación de bases se hace fuera de una conexión a una específica.
-- Durante despliegue real, se podría usar init scripts o herramientas de migración.

-- Esquema ms-clientes
-- Tabla personas y clientes
-- (Las apps usan Hibernate para auto-update, esto sirve como guía/documento requerido por Sofka)

/* CLIENTESDB */
-- PERSONA(id SERIAL PK, nombre, genero, edad, identificacion UNIQUE, direccion, telefono)
-- CLIENTE(id SERIAL PK, persona_id FK, clienteid UNIQUE, contrasena, estado boolean)

/* CUENTASDB */
-- CUENTA(id SERIAL PK, numero UNIQUE, tipo, saldo_inicial NUMERIC(14,2), estado boolean, cliente_id BIGINT)
-- MOVIMIENTO(id SERIAL PK, fecha TIMESTAMP WITH TIME ZONE, tipo, valor NUMERIC(14,2), saldo NUMERIC(14,2), cuenta_id FK)

-- Script de esquema para prueba Sofka
CREATE TABLE clientes (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    genero VARCHAR(20),
    edad INT,
    identificacion VARCHAR(20) UNIQUE NOT NULL,
    direccion VARCHAR(200),
    telefono VARCHAR(20),
    estado BOOLEAN NOT NULL
);

CREATE TABLE cuentas (
    id SERIAL PRIMARY KEY,
    numero_cuenta VARCHAR(20) UNIQUE NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    saldo_inicial NUMERIC(19,2) NOT NULL,
    estado BOOLEAN NOT NULL,
    cliente_id INT REFERENCES clientes(id)
);

CREATE TABLE movimientos (
    id SERIAL PRIMARY KEY,
    fecha TIMESTAMP WITH TIME ZONE NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    valor NUMERIC(19,2) NOT NULL,
    saldo NUMERIC(19,2) NOT NULL,
    cuenta_id INT REFERENCES cuentas(id)
);