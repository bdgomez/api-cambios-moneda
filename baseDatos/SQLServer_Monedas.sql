-- =====================================================================
-- Base de datos "Monedas" para SQL Server
-- =====================================================================
CREATE DATABASE Monedas
GO

USE Monedas
GO

CREATE TABLE Moneda(
	Id int IDENTITY(1,1) NOT NULL,
	CONSTRAINT pkMoneda_Id PRIMARY KEY (Id),
	Moneda nvarchar(100) NOT NULL,
	Sigla varchar(5) NOT NULL,
	Simbolo nvarchar(5) NULL,
	Emisor nvarchar(100) NULL,
	Imagen varbinary(max) NULL)

CREATE UNIQUE INDEX ixMoneda
	ON Moneda(Moneda)

CREATE TABLE Pais(
	Id int IDENTITY(1,1) NOT NULL,
	CONSTRAINT pkPais_Id PRIMARY KEY (Id),
	Pais nvarchar(50) NOT NULL,
	CodigoAlfa2 varchar(5) NULL,
	CodigoAlfa3 varchar(5) NULL,
	IdMoneda int NOT NULL,
	CONSTRAINT fkPais_Moneda FOREIGN KEY (IdMoneda) REFERENCES Moneda(Id),
	Mapa varbinary(max) NULL,
	Bandera varbinary(max) NULL)

CREATE UNIQUE INDEX ixPais
	ON Pais(Pais)

CREATE TABLE CambioMoneda(
	IdMoneda int NOT NULL,
	CONSTRAINT fkCambioMoneda_Moneda FOREIGN KEY (IdMoneda) REFERENCES Moneda(Id),
	Fecha date NOT NULL,
	Cambio float NOT NULL,
	CONSTRAINT pkCambioMoneda PRIMARY KEY (IdMoneda, Fecha))
GO

-- ---------------------- Datos de ejemplo ----------------------
INSERT INTO Moneda (Moneda, Sigla, Simbolo, Emisor) VALUES(N'Peso colombiano', 'COP', '$', N'Banco de la República');
INSERT INTO Moneda (Moneda, Sigla, Simbolo, Emisor) VALUES(N'Dólar estadounidense', 'USD', '$', N'Reserva Federal');
INSERT INTO Moneda (Moneda, Sigla, Simbolo, Emisor) VALUES(N'Euro', 'EUR', N'€', N'Banco Central Europeo');

INSERT INTO Pais (Pais, CodigoAlfa2, CodigoAlfa3, IdMoneda) SELECT 'Colombia', 'CO', 'COL', Id FROM Moneda WHERE Sigla = 'COP';
INSERT INTO Pais (Pais, CodigoAlfa2, CodigoAlfa3, IdMoneda) SELECT 'Estados Unidos', 'US', 'USA', Id FROM Moneda WHERE Sigla = 'USD';
INSERT INTO Pais (Pais, CodigoAlfa2, CodigoAlfa3, IdMoneda) SELECT 'Alemania', 'DE', 'DEU', Id FROM Moneda WHERE Sigla = 'EUR';
INSERT INTO Pais (Pais, CodigoAlfa2, CodigoAlfa3, IdMoneda) SELECT 'Francia', 'FR', 'FRA', Id FROM Moneda WHERE Sigla = 'EUR';

-- Valores de cambio de ejemplo (solo para probar la API)
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-01-01', 1926.83 FROM Moneda WHERE Sigla = 'COP';
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-02-01', 1950.10 FROM Moneda WHERE Sigla = 'COP';
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-03-01', 1978.45 FROM Moneda WHERE Sigla = 'COP';
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-04-01', 2003.20 FROM Moneda WHERE Sigla = 'COP';
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-01-01', 1.00 FROM Moneda WHERE Sigla = 'USD';
INSERT INTO CambioMoneda (IdMoneda, Fecha, Cambio) SELECT Id, '2018-01-01', 0.83 FROM Moneda WHERE Sigla = 'EUR';
GO
