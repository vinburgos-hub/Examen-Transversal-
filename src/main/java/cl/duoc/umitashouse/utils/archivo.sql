CREATE DATABASE umitas_house;

USE umitas_house;

CREATE TABLE umitas_house.caballo_retirado(
        id_caballo INT AUTO_INCREMENT PRIMARY KEY,
        codigo_caballo VARCHAR(12) NOT NULL UNIQUE, -- Formato: CAB-[TIPO]-[4 DÍGITOS]
        nombre VARCHAR(100) NOT NULL,
        edad_anios INT NOT NULL,
        peso_kg DECIMAL(6,2) NOT NULL,
        fecha_ingreso DATE NOT NULL,
        estado_salud VARCHAR(100) NOT NULL,
        estado_establo VARCHAR(30) NOT NULL, -- En cuarentena, Activo en el establo, En tratamiento, Dado de baja
        tipo VARCHAR(20) NOT NULL, -- TERAPIA, CRIA, RETIRO_PASIVO

    -- Datos propios: Caballo de Terapia (Equinoterapia)
        nivel_docilidad VARCHAR(20) NULL, -- Alto, Muy Alto
        horas_max_sesion INT NULL, -- Rango: 1 a 4

    -- Datos propios: Caballo de Cría
        pedigri_certificado VARCHAR(20) NULL, -- Grado 1, Grado 2, Nacional
        numero_crias INT NULL, -- Rango: 0 a 15

    -- Datos propios: Caballo de Retiro Pasivo
        nivel_movilidad VARCHAR(20) NULL, -- Normal, Asistida, Reducida
        requiere_medicacion BOOLEAN NULL -- TRUE (Sí), FALSE (No)
);

-- Ejemplo 1: Caballo de Terapia (los campos de Cría y Retiro Pasivo quedan en NULL)
INSERT INTO umitas_house.caballo_retirado VALUES(
        NULL,
        'CAB-TER-0014',
        'Relámpago',
        12,
        480.50,
        '2026-01-15',
        'Óptimo',
        'Activo en el establo',
        'TERAPIA',
        'Muy Alto',
        3,
        NULL,
        NULL,
        NULL,
        NULL
);
