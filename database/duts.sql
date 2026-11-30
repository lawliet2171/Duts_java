-- =========================================
--  DUTS - Dinero Digital UTS
--  Script de base de datos (MySQL 8)
-- =========================================
DROP DATABASE IF EXISTS duts_db;
CREATE DATABASE duts_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE duts_db;

CREATE TABLE usuarios (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    codigo         VARCHAR(20)  NOT NULL UNIQUE,
    correo         VARCHAR(100) NOT NULL UNIQUE,
    password       VARCHAR(64)  NOT NULL,      -- SHA-256
    programa       VARCHAR(100),
    rol            ENUM('ADMIN','USUARIO') NOT NULL DEFAULT 'USUARIO',
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movimientos (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id  INT NOT NULL,
    tipo        ENUM('INGRESO','EGRESO','ENVIADO','RECIBIDO','EVENTO') NOT NULL,
    monto       DECIMAL(12,2) NOT NULL,
    descripcion VARCHAR(255),
    fecha       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

CREATE TABLE eventos (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(150) NOT NULL,
    descripcion     TEXT,
    lugar           VARCHAR(150),
    fecha           DATETIME NOT NULL,
    cupos           INT NOT NULL DEFAULT 50,
    recompensa_duts DECIMAL(12,2) NOT NULL DEFAULT 0   -- 0 = no entrega DUTS
);

CREATE TABLE inscripciones (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id        INT NOT NULL,
    evento_id         INT NOT NULL,
    fecha_inscripcion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    asistio           BOOLEAN NOT NULL DEFAULT FALSE,
    UNIQUE (usuario_id, evento_id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (evento_id)  REFERENCES eventos(id)  ON DELETE CASCADE
);

-- ===== Datos de prueba =====
-- Contraseña de todos los usuarios: 123456
INSERT INTO usuarios (nombre, codigo, correo, password, programa, rol) VALUES
('Administrador UTS', 'ADMIN',     'admin@uts.edu.co',  SHA2('123456',256), 'Coordinación', 'ADMIN'),
('Jonathan Álvarez',  '1098000001','jonathan@uts.edu.co',SHA2('123456',256), 'Tecnología en Desarrollo de Sistemas Informáticos', 'USUARIO'),
('María Pérez',       '1098000002','maria@uts.edu.co',  SHA2('123456',256), 'Ingeniería de Sistemas', 'USUARIO');

INSERT INTO movimientos (usuario_id, tipo, monto, descripcion, fecha) VALUES
(2,'INGRESO', 100,'Bono de bienvenida', '2026-02-10 10:00:00'),
(2,'EVENTO',   50,'Asistencia a Semana de la Ciencia', '2026-03-15 14:00:00'),
(2,'EGRESO',   30,'Compra en cafetería', '2026-04-02 12:30:00'),
(2,'INGRESO',  80,'Monitoría', '2026-08-20 09:00:00'),
(2,'EGRESO',   20,'Fotocopias', '2026-09-05 11:00:00'),
(2,'EVENTO',   40,'Hackathon UTS', '2026-10-18 16:00:00'),
(3,'INGRESO', 100,'Bono de bienvenida', '2026-02-10 10:00:00'),
(3,'EGRESO',   15,'Biblioteca', '2026-05-12 08:00:00');

INSERT INTO eventos (nombre, descripcion, lugar, fecha, cupos, recompensa_duts) VALUES
('Hackathon UTS 2026', 'Maratón de programación de 24 horas.', 'Edificio A - Sala 301', '2026-12-05 08:00:00', 40, 60),
('Feria de Emprendimiento', 'Muestra de proyectos de emprendimiento estudiantil.', 'Plazoleta central', '2026-12-10 09:00:00', 100, 25),
('Charla: IA en la industria', 'Conferencia sobre inteligencia artificial aplicada.', 'Auditorio Mayor', '2026-12-12 15:00:00', 200, 15),
('Torneo de fútbol', 'Torneo interprogramas.', 'Cancha UTS', '2026-12-15 07:00:00', 60, 0),
('Concierto de fin de año', 'Evento cultural de cierre de semestre.', 'Auditorio Mayor', '2026-12-18 18:00:00', 300, 0);

INSERT INTO inscripciones (usuario_id, evento_id) VALUES (2,1),(2,3),(3,1);
