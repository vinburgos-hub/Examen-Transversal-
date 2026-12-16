-- Instalación nueva. Si ya existe la tabla original, usar actualizar_base.sql.
CREATE DATABASE IF NOT EXISTS umitas_house CHARACTER SET utf8mb4;
USE umitas_house;

CREATE TABLE IF NOT EXISTS cuidador (
                                        rut VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    especialidad VARCHAR(40) NOT NULL,
    turno VARCHAR(15) NOT NULL
    );

CREATE TABLE caballo_retirado (
                                  id_caballo INT AUTO_INCREMENT PRIMARY KEY,
                                  codigo_caballo VARCHAR(12) NOT NULL UNIQUE,
                                  nombre VARCHAR(100) NOT NULL,
                                  edad_anios INT NOT NULL,
                                  peso_kg DECIMAL(6,2) NOT NULL,
                                  fecha_ingreso DATE NOT NULL,
                                  estado_salud VARCHAR(100) NOT NULL,
                                  estado_establo VARCHAR(30) NOT NULL,
                                  tipo VARCHAR(20) NOT NULL,
                                  nivel_docilidad VARCHAR(20),
                                  horas_max_sesion INT,
                                  pedigri_certificado VARCHAR(20),
                                  numero_crias INT,
                                  nivel_movilidad VARCHAR(20),
                                  requiere_medicacion BOOLEAN,
                                  rut_cuidador VARCHAR(15) NOT NULL,
                                  FOREIGN KEY (rut_cuidador) REFERENCES cuidador(rut)
);

INSERT INTO cuidador (rut, nombre, telefono, especialidad, turno)
VALUES ('DEMO-1', 'Luz Ríos', '900000000', 'Rehabilitación', 'Mañana');

INSERT INTO caballo_retirado
(codigo_caballo, nombre, edad_anios, peso_kg, fecha_ingreso, estado_salud,
 estado_establo, tipo, nivel_docilidad, horas_max_sesion, rut_cuidador)
VALUES ('CAB-TER-0014', 'Relámpago', 12, 480.50, '2026-01-15', 'Óptimo',
        'Activo en el establo', 'TERAPIA', 'Muy Alto', 3, 'DEMO-1');
