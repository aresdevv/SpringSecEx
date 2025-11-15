-- Crear la base de datos
CREATE DATABASE springsecex_db;

-- Conectarse a la base de datos
\c springsecex_db;

-- La tabla 'users' será creada automáticamente por Hibernate
-- debido a la configuración spring.jpa.hibernate.ddl-auto=update

-- Script opcional para crear usuarios de prueba
-- Ejecutar después de que Hibernate cree la tabla

-- Insertar usuario de prueba (la contraseña debe ser codificada)
-- Este INSERT se puede ejecutar después de que la aplicación cree la tabla
-- INSERT INTO users (username, password) VALUES ('testuser', 'password123');
