-- =====================================================================
-- Base de datos "monedas" para PostgreSQL
-- PASO 1: ejecutar SOLO esta linea conectado a la base "postgres":
--         CREATE DATABASE monedas;
-- PASO 2: conectarse a la base "monedas" y ejecutar todo lo que sigue.
-- =====================================================================

CREATE TABLE moneda (
	id        INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	moneda    VARCHAR(100) NOT NULL,
	sigla     VARCHAR(5)   NOT NULL,
	simbolo   VARCHAR(5)   NULL,
	emisor    VARCHAR(100) NULL,
	imagen    BYTEA        NULL
);
CREATE UNIQUE INDEX ixmoneda ON moneda (moneda);

CREATE TABLE pais (
	id          INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	pais        VARCHAR(50) NOT NULL,
	codigoalfa2 VARCHAR(5)  NULL,
	codigoalfa3 VARCHAR(5)  NULL,
	idmoneda    INT         NOT NULL,
	mapa        BYTEA       NULL,
	bandera     BYTEA       NULL,
	CONSTRAINT fkpais_idmoneda FOREIGN KEY (idmoneda) REFERENCES moneda (id)
);
CREATE UNIQUE INDEX ixpais ON pais (pais);

CREATE TABLE cambiomoneda (
	idmoneda INT              NOT NULL,
	fecha    DATE             NOT NULL,
	cambio   DOUBLE PRECISION NOT NULL,
	CONSTRAINT pkcambiomoneda PRIMARY KEY (idmoneda, fecha),
	CONSTRAINT fkcambiomoneda_idmoneda FOREIGN KEY (idmoneda) REFERENCES moneda (id)
);

-- ---------------------- Datos de ejemplo ----------------------
INSERT INTO moneda (moneda, sigla, simbolo, emisor) VALUES
	('Peso colombiano', 'COP', '$', 'Banco de la República'),
	('Dólar estadounidense', 'USD', '$', 'Reserva Federal'),
	('Euro', 'EUR', '€', 'Banco Central Europeo');

INSERT INTO pais (pais, codigoalfa2, codigoalfa3, idmoneda)
	SELECT 'Colombia', 'CO', 'COL', id FROM moneda WHERE sigla = 'COP';
INSERT INTO pais (pais, codigoalfa2, codigoalfa3, idmoneda)
	SELECT 'Estados Unidos', 'US', 'USA', id FROM moneda WHERE sigla = 'USD';
INSERT INTO pais (pais, codigoalfa2, codigoalfa3, idmoneda)
	SELECT 'Alemania', 'DE', 'DEU', id FROM moneda WHERE sigla = 'EUR';
INSERT INTO pais (pais, codigoalfa2, codigoalfa3, idmoneda)
	SELECT 'Francia', 'FR', 'FRA', id FROM moneda WHERE sigla = 'EUR';

-- Valores de cambio de ejemplo (solo para probar la API)
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-01-01', 1926.83 FROM moneda WHERE sigla = 'COP';
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-02-01', 1950.10 FROM moneda WHERE sigla = 'COP';
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-03-01', 1978.45 FROM moneda WHERE sigla = 'COP';
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-04-01', 2003.20 FROM moneda WHERE sigla = 'COP';
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-01-01', 1.00 FROM moneda WHERE sigla = 'USD';
INSERT INTO cambiomoneda (idmoneda, fecha, cambio)
	SELECT id, DATE '2018-01-01', 0.83 FROM moneda WHERE sigla = 'EUR';
