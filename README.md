# Estampas Mundial 2026

Proyecto para gestionar la colección de estampas del Mundial 2026: seguimiento de estampas obtenidas, control de repetidas, visualización y API REST simple.

## Resumen

Esta aplicación es un proyecto Spring Boot pequeño que modela un álbum oficial de estampas para el Mundial 2026. Permite:

- Registrar las estampas del álbum (secciones especiales + equipos).
- Marcar una estampa como obtenida (toggle).
- Registrar y contabilizar estampas repetidas (sumar/restar).
- Consultar el inventario completo vía API REST y ver un frontend estático.

El proyecto usa una base de datos H2 en archivo local para persistencia y carga automáticamente la estructura del álbum al arrancar si la base está vacía.

## Funcionalidades principales

- Inicialización automática de la colección (`DataInitializer`).
- Endpoints REST para listar estampas, alternar su estado y manejar repetidas (`EstampaController`).
- Repositorio JPA sencillo con consultas mínimas (`EstampaRepository`).
- Interfaz estática (single-page) en `src/main/resources/static/index.html` para visualizar y manejar el álbum.
- Base de datos H2 para almacenamiento local con consola accesible.

## Implementación (alto nivel)

- Lenguaje: Java 17+ (Spring Boot)
- Persistencia: Spring Data JPA + H2
- Frontend: HTML/CSS/JS estático servido desde `src/main/resources/static`.

## Modelo de datos

Entidad principal: `Estampa`.

- Campos relevantes:
  - `id` (Long): Identificador.
  - `equipo` (String): Nombre del equipo o sección (ej: `FWC`, `Coca Cola`, `Mexico`).
  - `numero` (Integer): Número de la estampa dentro de la sección.
  - `obtenida` (Boolean): Si ya la tienes en tu álbum.
  - `repetidas` (Integer): Cantidad de copias extra (repetidas) disponibles.

Ver la implementación en: [src/main/java/com/album/mundial/Estampa.java](src/main/java/com/album/mundial/Estampa.java)

## Endpoints REST

Base: `GET /api/estampas`

- `GET /api/estampas` — devuelve todas las estampas (JSON).
- `PUT /api/estampas/{id}` — alterna `obtenida` (toggle) para la estampa con id `{id}`.
- `PUT /api/estampas/{id}/repetida/{operacion}` — actualiza el contador de repetidas; `{operacion}` puede ser `sumar` o `restar`.

Ejemplos de uso:

Obtener todas las estampas:

```bash
curl -s http://localhost:8080/api/estampas | jq '.[0:5]'
```

Marcar/alternar una estampa (id = 12):

```bash
curl -X PUT http://localhost:8080/api/estampas/12
```

Sumar una repetida a la estampa 12 (y marcarla como obtenida):

```bash
curl -X PUT http://localhost:8080/api/estampas/12/repetida/sumar
```

Quitar una repetida (si existe):

```bash
curl -X PUT http://localhost:8080/api/estampas/12/repetida/restar
```

Consulta el código del controlador en: [src/main/java/com/album/mundial/EstampaController.java](src/main/java/com/album/mundial/EstampaController.java)

## Inicialización de datos

Al arrancar, si la base de datos está vacía, `DataInitializer` crea las secciones oficiales:

- `FWC` (19 estampas)
- Equipos regulares (lista de equipos; cada uno con 20 estampas)
- `Coca Cola` (14 estampas)

Puedes revisar la lista completa en: [src/main/java/com/album/mundial/DataInitializer.java](src/main/java/com/album/mundial/DataInitializer.java)

## Frontend

Hay una interfaz estática minimalista en: [src/main/resources/static/index.html](src/main/resources/static/index.html). Permite:

- Ver progreso general (adquiridas, faltantes, repetidas).
- Navegar por secciones y equipos.
- Abrir el modal de un equipo para ver sus estampas y marcar como obtenidas.
- Gestionar repetidas desde la UI (suma/resta de repetidas).

La UI consume la API REST descrita arriba.

## Configuración y ejecución

Requisitos:

- Java 17+ instalado.
- Maven 3.6+ (opcional si usas el wrapper `mvnw`).

Arrancar en modo desarrollo (desde la raíz del proyecto):

```bash
./mvnw spring-boot:run
```

O construir y ejecutar el jar:

```bash
./mvnw package -DskipTests
java -jar target/EstampasMundial-0.0.1-SNAPSHOT.jar
```

Acceder a la app (frontend): `http://localhost:8080/`

API base: `http://localhost:8080/api/estampas`

Consola H2 (UI web): `http://localhost:8080/h2-console` (usar `jdbc:h2:file:./mundial-db` como URL, usuario `sa` y contraseña `password` si no cambiaste `application.properties`).

Archivo de configuración: [src/main/resources/application.properties](src/main/resources/application.properties)

## Tests

Hay pruebas básicas en `test/` para validar el arranque de la aplicación: [test/java/com/album/mundial/DemoApplicationTests.java](test/java/com/album/mundial/DemoApplicationTests.java)

Ejecutar tests:

```bash
./mvnw test
```

## Estructura del proyecto (rápida)

- [src/main/java/com/album/mundial/Estampa.java](src/main/java/com/album/mundial/Estampa.java) — Entidad JPA.
- [src/main/java/com/album/mundial/EstampaController.java](src/main/java/com/album/mundial/EstampaController.java) — Endpoints REST.
- [src/main/java/com/album/mundial/EstampaRepository.java](src/main/java/com/album/mundial/EstampaRepository.java) — Repositorio JPA.
- [src/main/java/com/album/mundial/DataInitializer.java](src/main/java/com/album/mundial/DataInitializer.java) — Carga inicial del álbum.
- [src/main/resources/static/index.html](src/main/resources/static/index.html) — UI estática.

## Buenas prácticas y extensiones sugeridas

- Añadir autenticación si se desea llevar perfiles de usuario.
- Añadir endpoints para consultas filtradas (por equipo, por obtenidas/faltantes).
- Añadir export/import CSV para backups del inventario.
- Persistencia en una base de datos externa (Postgres) para multiusuario.

## Contribuir

1. Haz fork.
2. Crea una rama: `feature/mi-cambio`.
3. Haz commit y PR.

## Licencia

Este repositorio es un proyecto personal/demo. Añade la licencia que prefieras.

---

Si quieres que haga un commit automático con este `README.md` o que modifique el contenido (p. ej. agregar más ejemplos de uso, endpoints, o una sección de API detallada con tipos), dime y lo hago.
