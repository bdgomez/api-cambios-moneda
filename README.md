# API REST de Cambios de Moneda (Spring Boot)

Taller 7 – Bases de Datos – Institución Universitaria de Envigado.
API REST en **Spring Boot 3 + Spring Data JPA** para el modelo `moneda`, `pais` y `cambiomoneda`.
Funciona con **PostgreSQL** (configuración por defecto) o **SQL Server**.

## Requisitos
- JDK 17
- PostgreSQL (o SQL Server)
- Maven (o VS Code con *Extension Pack for Java* y *Spring Boot Extension Pack*, como indica la guía del taller)

## 1. Crear la base de datos
- **PostgreSQL:** ejecutar `baseDatos/PostgreSQL_Monedas.sql` (las instrucciones están al inicio del archivo).
- **SQL Server:** ejecutar `baseDatos/SQLServer_Monedas.sql`.

Los scripts incluyen datos de ejemplo (COP, USD, EUR, algunos países y cambios de COP entre enero y abril de 2018).

## 2. Configurar la conexión
Editar `src/main/resources/application.properties` y ajustar usuario y contraseña
(`spring.datasource.username` y `spring.datasource.password`).
Para usar SQL Server, comentar las 3 líneas de PostgreSQL y descomentar las 3 de SQL Server.

## 3. Ejecutar
- En VS Code: abrir la carpeta, ir al *Spring Boot Dashboard* y pulsar **Run** (o F5 sobre `ApiMonedasApplication.java`).
- Con Maven: `mvn spring-boot:run`

La API queda en `http://localhost:8080`.

## Operaciones disponibles

| Tabla | Método | Ruta | Descripción |
|---|---|---|---|
| Moneda | GET | `/api/monedas/listar` | Listar todas |
| Moneda | GET | `/api/monedas/obtener/{id}` | Obtener una |
| Moneda | POST | `/api/monedas/agregar` | Crear |
| Moneda | PUT | `/api/monedas/modificar` | Modificar |
| Moneda | DELETE | `/api/monedas/eliminar/{id}` | Eliminar |
| Moneda | GET | `/api/monedas/listarporperiodo` | **Cambios de una moneda en un rango de fechas** (datos en el body) |
| Moneda | GET | `/api/monedas/listarporperiodo/{idMoneda}?desde=aaaa-mm-dd&hasta=aaaa-mm-dd` | Lo mismo, con parámetros en la URL |
| País | GET | `/api/paises/listar` | Listar todos |
| País | GET | `/api/paises/obtener/{id}` | Obtener uno |
| País | POST | `/api/paises/agregar` | Crear |
| País | PUT | `/api/paises/modificar` | Modificar |
| País | DELETE | `/api/paises/eliminar/{id}` | Eliminar |
| Cambio | GET | `/api/cambios/listar` | Listar todos |
| Cambio | GET | `/api/cambios/obtener/{idMoneda}/{fecha}` | Obtener uno |
| Cambio | POST | `/api/cambios/agregar` | Crear |
| Cambio | PUT | `/api/cambios/modificar` | Modificar |
| Cambio | DELETE | `/api/cambios/eliminar/{idMoneda}/{fecha}` | Eliminar |

## Ejemplos para Postman

**Agregar moneda** – `POST http://localhost:8080/api/monedas/agregar` (Body → raw → JSON)
```json
{
    "id": 0,
    "nombre": "Barra Costeña",
    "sigla": "BAR",
    "emisor": "Banco Costeño",
    "simbolo": "B$"
}
```

**Listar cambios por periodo** – `GET http://localhost:8080/api/monedas/listarporperiodo` (Body → raw → JSON)
```json
{
    "desde": "2018-01-01",
    "hasta": "2018-06-01",
    "sigla": "COP"
}
```
En lugar de `"sigla"` también se puede enviar `"idMoneda": 1`.

**Agregar país** – `POST http://localhost:8080/api/paises/agregar`
```json
{
    "nombre": "Perú",
    "codigoAlfa2": "PE",
    "codigoAlfa3": "PER",
    "moneda": { "id": 1 }
}
```

**Agregar cambio** – `POST http://localhost:8080/api/cambios/agregar`
```json
{
    "moneda": { "id": 1 },
    "fecha": "2018-05-01",
    "valor": 2010.55
}
```

## Estructura del proyecto
```
src/main/java/apimonedas/api
├── controladores   (MonedaControlador, PaisControlador, CambioMonedaControlador, ManejadorErrores)
├── dominio         (Moneda, Pais, CambioMoneda, CambioMonedaId)
│   └── dtos        (PeriodoDto)
├── repositorios    (MonedaRepositorio, PaisRepositorio, CambioMonedaRepositorio)
└── ApiMonedasApplication.java
```
