# Platmo - Backend (API REST)

API REST desarrollada con **Spring Boot** que da servicio a la aplicacion movil
Platmo. Gestiona usuarios (registro y autenticacion) y nodos.

Proyecto academico desarrollado en el contexto de la carrera de Analista
Programador (DUOC UC).

## Stack

- **Java 17**
- **Spring Boot 3.5.6** (Web + Data JPA)
- **MySQL** como base de datos
- **BCrypt** para el hashing de contrasenas
- **Maven** como gestor de dependencias

## Arquitectura

El proyecto sigue una arquitectura por capas:

```
controller/   -> expone los endpoints REST
service/      -> logica de negocio y validaciones
repository/   -> acceso a datos (Spring Data JPA)
model/        -> entidades JPA
```

## Endpoints

| Metodo | Ruta | Descripcion |
|---|---|---|
| POST | `/usuarios/registrar` | Registra un usuario nuevo |
| POST | `/usuarios/login` | Valida credenciales |
| GET | `/nodos` | Lista los nodos |

## Seguridad

- Las contrasenas se almacenan **hasheadas con BCrypt**, nunca en texto plano.
- Las credenciales de la base de datos se leen desde **variables de entorno**;
  no estan escritas en el codigo.
- No se registran credenciales en los logs.

## Como ejecutarlo

### 1. Configura la base de datos

Crea la base de datos en MySQL:
```sql
CREATE DATABASE mi_basedatos;
```

### 2. Define tus credenciales

Opcion A (recomendada) - variables de entorno:
```bash
set DB_URL=jdbc:mysql://localhost:3306/mi_basedatos?useSSL=false&serverTimezone=UTC
set DB_USER=tu_usuario
set DB_PASSWORD=tu_password
```

Opcion B - archivo local:
```bash
copy src\main\resources\application.properties.example src\main\resources\application-local.properties
```
Edita ese archivo con tus credenciales. Esta en `.gitignore`, no se sube a git.

### 3. Ejecuta

```bash
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Aplicacion movil

El cliente Android de este backend esta en el repositorio
[app](https://github.com/pablomzzz/app) (Kotlin + Jetpack Compose).
