CREATE DATABASE IF NOT EXISTS instituto;
USE instituto;

CREATE TABLE IF NOT EXISTS estudiante (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(5,2) NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS asignatura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL,
    horas INT NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiante(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL) OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

CREATE TABLE IF NOT EXISTS notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
    asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiante(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignatura(id),
    FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

INSERT IGNORE INTO estudiante (id, nombre, apellido, carrera, edad, promedio) VALUES
(1, 'Ana', 'Lopez', 'Desarrollo de Software', 20, 0),
(2, 'Luis', 'Perez', 'Desarrollo de Software', 21, 0);

INSERT IGNORE INTO asignatura (id, codigo, nombre, creditos, horas) VALUES
(1, 'POO101', 'Programacion Orientada a Objetos', 4, 64);

INSERT IGNORE INTO usuarios (usuario, contrasena, perfil, estudiante_id) VALUES
('ana', SHA2('ana123',256), 'ESTUDIANTE', 1),
('luis', SHA2('luis123',256), 'ESTUDIANTE', 2),
('profesor', SHA2('profe123',256), 'PROFESOR', NULL);

SELECT * FROM estudiante;
SELECT * FROM asignatura;
