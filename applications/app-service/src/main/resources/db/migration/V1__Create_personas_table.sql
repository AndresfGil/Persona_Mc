-- Migración Flyway V1: Crear tabla de personas
-- Base de datos: bootcamp-personas

CREATE TABLE IF NOT EXISTS `personas` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(50) NOT NULL,
    `correo` VARCHAR(90) NOT NULL,
    INDEX `idx_correo` (`correo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

