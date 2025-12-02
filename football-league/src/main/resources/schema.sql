DROP TABLE IF EXISTS partidos;
DROP TABLE IF EXISTS equipos_liga;
DROP TABLE IF EXISTS ligas;
DROP TABLE IF EXISTS equipos;

CREATE TABLE equipos (
    id              SERIAL PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL UNIQUE,
    anio_fundacion  SMALLINT NOT NULL,
    comuna_local    VARCHAR(80) NOT NULL,
    historia        TEXT NOT NULL
);

CREATE TABLE ligas (
    id             SERIAL PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    anio           SMALLINT NOT NULL,
    fecha_inicio   DATE NOT NULL,
    fecha_fin      DATE NOT NULL,
    descripcion    TEXT
);

CREATE TABLE equipos_liga (
    liga_id     INT NOT NULL REFERENCES ligas(id),
    equipo_id   INT NOT NULL REFERENCES equipos(id),
    PRIMARY KEY (liga_id, equipo_id)
);

CREATE TABLE partidos (
    id                  SERIAL PRIMARY KEY,
    liga_id             INT NOT NULL REFERENCES ligas(id),
    jornada             SMALLINT NOT NULL,
    fecha               DATE NOT NULL,
    hora_inicio         TIME NOT NULL,
    equipo_local_id     INT NOT NULL REFERENCES equipos(id),
    equipo_visita_id    INT NOT NULL REFERENCES equipos(id),
    goles_local         SMALLINT,
    goles_visita        SMALLINT,
    estado              VARCHAR(20) DEFAULT 'PROGRAMADO',
    CONSTRAINT chk_equipos_distintos CHECK (equipo_local_id <> equipo_visita_id)
);

-- Note: H2 in PostgreSQL mode should support EXTRACT(DOW FROM fecha)
-- If not, we might need to adjust or remove this constraint for the test environment.
ALTER TABLE partidos
ADD CONSTRAINT chk_fin_de_semana
CHECK (EXTRACT(DOW FROM fecha) IN (0, 6));
