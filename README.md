# CrudAlumnos

API REST de gestión académica hecha con Spring Boot. Permite administrar alumnos, profesores, materias, comisiones, inscripciones y asignaciones docentes.

Es un proyecto personal para practicar desarrollo backend: persistencia, seguridad, validación y manejo de errores.

## Tecnologías

- Java 17 y Spring Boot 4
- Spring Data JPA y PostgreSQL 16
- Spring Security, JWT y BCrypt
- Bean Validation
- Swagger / OpenAPI (springdoc)
- Docker Compose para la base de datos
- Maven, JUnit y Mockito

## Características

- Registro e inicio de sesión con JWT, sin sesiones en el servidor.
- Roles `USER` y `ADMIN`: solo `ADMIN` puede borrar materias.
- DTOs de entrada y salida separados de las entidades.
- Paginación y orden, con control de los campos por los que se puede ordenar.
- Formato común de respuesta y manejo global de errores.
- Reglas de negocio, por ejemplo:
  - Un alumno no puede inscribirse dos veces en la misma materia.
  - No se puede anular una inscripción que ya tiene nota final.
  - No se puede asignar dos veces el mismo profesor a una comisión.

## Estructura

El código sigue una arquitectura en capas: los controllers reciben las peticiones, los services aplican las reglas de negocio y los repositories acceden a la base.

```text
src/main/java/com/bauti
├── config         Configuración de seguridad
├── controllers    Endpoints
├── dtos           Datos de entrada y salida
├── entities       Entidades JPA
├── exceptions     Excepciones y manejo global de errores
├── jwt            Creación y validación de tokens
├── mappers        Conversión entre entidades y DTOs
├── repositories   Acceso a datos
├── services       Lógica de negocio
└── utilities      Formato de respuesta y paginación
```

## Cómo ejecutarlo

### Requisitos

- JDK 17 o superior
- Docker con Docker Compose

### 1. Clonar el repositorio

```bash
git clone https://github.com/Ferpili/CrudAlumnos.git
cd CrudAlumnos
```

### 2. Configurar las variables

Creá un archivo `.env` en la raíz del proyecto. Git lo ignora, así que no se sube al repositorio.

```properties
DB_NAME=crud_alumnos
DB_USER=crud_user
DB_PASSWORD=reemplazar_por_una_contraseña
DB_URL=jdbc:postgresql://localhost:5432/crud_alumnos
JWT_SECRET=reemplazar_por_una_clave_en_base64
JWT_EXPIRATION=3600000
```

| Variable | Descripción |
|---|---|
| `DB_NAME` | Nombre de la base que crea Docker |
| `DB_USER` y `DB_PASSWORD` | Usuario y contraseña de PostgreSQL |
| `DB_URL` | Dirección de la base; tiene que terminar con el valor de `DB_NAME` |
| `JWT_SECRET` | Clave en Base64 de al menos 32 bytes, usada para firmar los tokens |
| `JWT_EXPIRATION` | Duración del token en milisegundos (`3600000` = 1 hora) |

Para generar `JWT_SECRET` (en Windows, desde Git Bash):

```bash
openssl rand -base64 32
```

### 3. Iniciar la base de datos

```bash
docker compose up -d
```

### 4. Iniciar la API

Spring Boot no carga el `.env` automáticamente, por eso se indica al iniciar.

Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.config.import=file:.env[.properties]"
```

Linux o macOS:

```bash
sh mvnw spring-boot:run "-Dspring-boot.run.arguments=--spring.config.import=file:.env[.properties]"
```

La API queda disponible en `http://localhost:8080`. Las tablas se crean automáticamente al iniciar.

## Documentación interactiva

Con la API en marcha:

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI:** `http://localhost:8080/v3/api-docs`

Swagger UI sirve para consultar los endpoints. Para usar los que están protegidos hay que enviar el token en el header `Authorization`, por ejemplo con Postman o `curl`.

## Autenticación

1. Registrá un usuario en `POST /api/v1/auth/register` o iniciá sesión en `POST /api/v1/auth/login`:

   ```json
   {
     "username": "usuario",
     "password": "contraseña"
   }
   ```

2. Copiá el token que viene en el campo `data` de la respuesta.

3. Envialo en el resto de las peticiones:

   ```text
   Authorization: Bearer <token>
   ```

Los usuarios nuevos siempre tienen el rol `USER`. En un entorno local, se puede asignar el rol `ADMIN` desde la base:

```sql
UPDATE usuario SET rol = 'ADMIN' WHERE username = 'usuario';
```

## Endpoints

Todas las rutas empiezan con `/api/v1`. Salvo las de autenticación, todas requieren un token.

### Autenticación

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/auth/register` | Registrar un usuario |
| POST | `/auth/login` | Iniciar sesión |

### Alumnos

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/alumnos` | Listar alumnos (paginado) |
| GET | `/alumnos/{id}` | Obtener un alumno |
| GET | `/alumnos/{id}/materias` | Obtener su historia académica |
| POST | `/alumnos` | Crear un alumno |
| PATCH | `/alumnos/{id}` | Actualizar algunos datos |
| DELETE | `/alumnos/{id}` | Borrar un alumno |

### Profesores

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/profesores` | Listar profesores (paginado) |
| GET | `/profesores/{id}` | Obtener un profesor |
| POST | `/profesores` | Crear un profesor |
| PATCH | `/profesores/{id}` | Actualizar algunos datos |
| DELETE | `/profesores/{id}` | Borrar un profesor |

### Materias

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/materias` | Listar materias |
| GET | `/materias/{id}` | Obtener una materia |
| POST | `/materias` | Crear una materia |
| PATCH | `/materias/{id}` | Actualizar algunos datos |
| DELETE | `/materias/{id}` | Borrar una materia (solo `ADMIN`) |

### Comisiones

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/comisiones/{idMateria}/materia` | Listar las comisiones de una materia (paginado) |
| GET | `/comisiones/{idMateria}/materia/{idComision}` | Obtener una comisión de una materia |
| POST | `/comisiones` | Crear una comisión |
| DELETE | `/comisiones/{id}` | Borrar una comisión |

### Inscripciones

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/inscripciones/{idAlumno}/alumno` | Listar las inscripciones de un alumno (paginado) |
| GET | `/inscripciones/{idMateria}/materia` | Listar las inscripciones de una materia (paginado) |
| POST | `/inscripciones` | Inscribir a un alumno |
| DELETE | `/inscripciones/{idInscripcion}` | Anular una inscripción |

### Asignaciones docentes

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/asignaciones/{idAsignacion}` | Obtener una asignación |
| GET | `/asignaciones/profesores/{idProfesor}` | Listar las asignaciones de un profesor |
| GET | `/asignaciones/comisiones/{idComision}` | Listar las asignaciones de una comisión |
| POST | `/asignaciones` | Asignar un profesor a una comisión |
| DELETE | `/asignaciones/{idAsignacion}` | Borrar una asignación |

Los listados paginados aceptan `page`, `size` y `sort`. Por defecto devuelven 10 resultados ordenados por `id`:

```text
GET /api/v1/alumnos?page=0&size=5&sort=nYAp,asc
```

## Respuestas y errores

Las respuestas de los controllers que tienen contenido usan el mismo formato. Los listados paginados también incluyen `metadata`.

```json
{
  "status": "SUCCESS",
  "message": "Alumno Encontrado",
  "data": {
    "id": 1,
    "nYAp": "Ana Pérez",
    "universidad": "UNLaM"
  },
  "ahora": "2026-11-30T15:30:00"
}
```

| Código | Cuándo se devuelve |
|---|---|
| 400 | Datos inválidos u otros errores de la operación |
| 403 | Falta el token o el usuario no tiene permiso |
| 404 | El recurso pedido no existe |
| 409 | El recurso ya existe |

## Tests

Estos tests verifican rutas y validación, y no necesitan la base de datos.

Windows:

```powershell
.\mvnw.cmd test "-Dtest=RutasYValidacionTests"
```

Linux o macOS:

```bash
sh mvnw test "-Dtest=RutasYValidacionTests"
```

`BautiApplicationTests` levanta la aplicación completa, por lo que necesita la base en marcha y las variables configuradas en el entorno.

## Autor

Bautista Ríos Di Gaeta, estudiante de Ingeniería en Informática en la UNLaM. [GitHub](https://github.com/Ferpili) | [LinkedIn](https://linkedin.com/in/bautista-rios-b715643a0)
