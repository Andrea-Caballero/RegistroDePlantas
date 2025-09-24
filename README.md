# Registro de plantas

API RESTful en **Java + Spring Boot** para registrar **plantas** y sus **riegos asociados**, siguiendo **principios de Clean Architecture**.  
La aplicación está **dockerizada**, utiliza una **base de datos relacional** y cuenta con **pruebas automáticas** (unitarias e integración).


**Planta**
- `id`: identificador único.
- `nickname`: apodo único (máx. 50 caracteres, obligatorio).
- `species`: especie (máx. 100 caracteres, obligatorio).
- `createdAt`: fecha de registro.

**Riego**
- `id`: identificador único.
- `plantId`: referencia a la planta.
- `date`: fecha del riego (única por planta).
- `ml`: cantidad de agua (10–2000 ml).
- `createdAt`: fecha de registro.

### Endpoints

#### Plantas
- `POST /plantas` → Crear planta.
- `GET /plantas` → Listar todas las plantas (paginado).
- `GET /plantas/{id}` → Obtener detalle de una planta.
- `DELETE /plantas/{id}` → Eliminar planta (solo si no tiene riegos).

#### Riegos
- `POST/plantas/{plantaId}/riegos` → Registrar riego para una planta.
- `GET /plantas/{plantaId}/riegos` → Listar riegos de una planta con filtros `from` y `to`.

**Reglas especiales:**
- No más de un riego por planta en la misma fecha.
- `ml` debe estar en el rango **10–2000**.

---

##  Requerimientos No Funcionales

- Arquitectura basada en **Clean Architecture**: separación de capas dominio, aplicación, infraestructura y controladores.
- Manejo consistente de errores (HTTP 400/404/409).
- **MySQL** con índices y constraints para unicidad.
- Migraciones gestionadas con **Liquibase**.
- Documentación de API con **Swagger/OpenAPI**.
- Cobertura de pruebas mínima: **60%+**.

---

##  Docker

El proyecto incluye:
- **Dockerfile** → Imagen de la aplicación.
- **docker-compose.yml** → Orquesta la aplicación + base de datos.

###  Levantar la aplicación
```bash
docker compose up --build

Esto levantará:
app → Spring Boot (puerto 8080)
db → MySQL/PostgreSQL (puerto 3306 o 5432)

Testing
Ejecutar las pruebas automáticas:
mvn test
-Tipos de pruebas incluidas:
Unitarias → capa de dominio y casos de uso.
Integración → endpoints REST (DB en memoria o contenedor de prueba).

Documentación de API
Una vez levantada la app, la documentación estará disponible en:
http://localhost:8080/swagger-ui.html

Autor
Andrea Motta