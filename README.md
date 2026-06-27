# 🐕 Refugio de Mascotas "Patitas al Rescate" - Autenticación con JWT

![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)
![JWT](https://img.shields.io/badge/JWT-Authentication-black?style=for-the-badge)
![BCrypt](https://img.shields.io/badge/BCrypt-Security-success?style=for-the-badge)

---

## 📖 Descripción

Este proyecto corresponde al desarrollo del taller **Criptografía y Seguridad Básica con JWT**, implementado con **Spring Boot** y **PostgreSQL**.

Durante el desarrollo se implementa un sistema de autenticación para el refugio de mascotas **"Patitas al Rescate"**, mostrando la evolución de un sistema inseguro que almacena contraseñas en texto plano hasta una solución más robusta utilizando **BCrypt** para el almacenamiento seguro de contraseñas y **JSON Web Token (JWT)** para la autenticación Stateless.

---

# 🚀 Tecnologías utilizadas

- ☕ Java 25
- 🌱 Spring Boot
- 🌐 Spring Web
- 🗄 Spring Data JPA
- 🐘 PostgreSQL
- 🔐 BCrypt (jBCrypt)
- 🎫 JWT (Auth0 Java JWT)
- 📦 Maven
- 🧪 Postman

---

# 📂 Estructura del proyecto

```text
src
└── main
    └── java
        └── com.krakedev.jwt
            │
            ├── controllers
            │      AuthController.java
            │
            ├── entidades
            │      Usuario.java
            │
            ├── repositories
            │      UsuarioRepository.java
            │
            ├── services
            │      UsuarioService.java
            │
            ├── utils
            │      JwtUtil.java
            │
            └── JwtApplication.java
```

---

# 🗄️ Base de Datos

## Crear la base de datos

```sql
CREATE DATABASE jwt_db;
```

## Crear la tabla

```sql
CREATE TABLE usuarios(
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    rol VARCHAR(20) NOT NULL
);
```

---

# ⚙️ Configuración

Configurar el archivo **application.properties**

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/jwt_db
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

# 📦 Dependencias

## BCrypt

```xml
<dependency>
    <groupId>org.mindrot</groupId>
    <artifactId>jbcrypt</artifactId>
    <version>0.4</version>
</dependency>
```

## JWT

```xml
<dependency>
    <groupId>com.auth0</groupId>
    <artifactId>java-jwt</artifactId>
    <version>4.4.0</version>
</dependency>
```

---

# 🎯 Objetivos

- Implementar un sistema de autenticación.
- Comprender los riesgos de almacenar contraseñas en texto plano.
- Aplicar hashing mediante BCrypt.
- Implementar autenticación Stateless utilizando JWT.
- Proteger endpoints mediante tokens.

---

# ✅ Hito 1 - Registro y Login Vulnerable

## Funcionalidades implementadas

- Registro de usuarios.
- Inicio de sesión.
- Persistencia de contraseñas en texto plano.
- Validación mediante `.equals()`.

### Registrar usuario

**POST**

```
/api/auth/registrar
```

Body

```json
{
    "username": "adoptante_pedro",
    "password": "mi_clave_secreta_123",
    "rol": "USER"
}
```

### Login

**POST**

```
/api/auth/login
```

Body

```json
{
    "username": "adoptante_pedro",
    "password": "mi_clave_secreta_123"
}
```

> ⚠️ Este hito fue desarrollado únicamente con fines académicos para evidenciar la vulnerabilidad del almacenamiento de contraseñas en texto plano.

---

# 🔐 Hito 2 - Protección con BCrypt

Se reemplazó el almacenamiento en texto plano por un **hash criptográfico** utilizando BCrypt.

## Flujo

```text
Contraseña
      │
      ▼
BCrypt.hashpw()
      │
      ▼
Hash BCrypt
      │
      ▼
Guardar en PostgreSQL
```

Durante el login se utiliza:

```java
BCrypt.checkpw(passwordIngresada, hashGuardado);
```

Con este cambio las contraseñas ya no pueden recuperarse desde la base de datos.

---

# 🎫 Hito 3 - Generación del Token JWT

Una vez autenticado el usuario, el servidor genera un JWT firmado digitalmente.

El token contiene:

- Username
- Rol
- Fecha de emisión
- Fecha de expiración (30 minutos)

Respuesta:

```json
{
    "token":"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

# 🔒 Hito 4 - Protección del Endpoint

Se implementó un endpoint protegido mediante JWT.

## Endpoint

```
GET /api/auth/perfil
```

### Header

```
Authorization: Bearer TU_TOKEN
```

Respuesta

```
Bienvenido voluntario_carlos. Tu rol es: ADMIN
```

Si el token es inválido o fue modificado:

```
401 Unauthorized
```

---

# 📮 API REST

| Método | Endpoint | Descripción |
|---------|----------|-------------|
| POST | `/api/auth/registrar` | Registrar usuario |
| POST | `/api/auth/login` | Iniciar sesión |
| GET | `/api/auth/perfil` | Endpoint protegido |

---

# 🧪 Pruebas realizadas

✔ Registro de usuarios

✔ Inicio de sesión

✔ Hashing de contraseñas

✔ Generación de JWT

✔ Validación del token

✔ Rechazo de tokens modificados

✔ Rechazo de tokens expirados

---

# 🔐 Flujo de autenticación

```text
               Usuario
                  │
                  ▼
          POST /login
                  │
                  ▼
          UsuarioService
                  │
                  ▼
        BCrypt.checkpw()
                  │
        Credenciales válidas
                  │
                  ▼
      JwtUtil.generarToken()
                  │
                  ▼
         JWT firmado
                  │
                  ▼
       Cliente almacena Token
                  │
                  ▼
         GET /api/auth/perfil
Authorization: Bearer TOKEN
                  │
                  ▼
      JwtUtil.validarToken()
                  │
          Token válido
                  │
                  ▼
          Acceso permitido
```

---

# 📚 Conceptos aprendidos

- Autenticación
- Autorización
- Hashing
- BCrypt
- JSON Web Token (JWT)
- Firma Digital
- API REST
- Spring Boot
- Spring Data JPA
- PostgreSQL

---

# 👨‍💻 Autor

**Paul Arias**

Proyecto desarrollado como parte del taller de **Criptografía y Seguridad Básica con JWT**, implementado con Spring Boot, PostgreSQL, BCrypt y JSON Web Token.

---

# 📄 Licencia

Este proyecto tiene fines exclusivamente educativos y fue desarrollado para el aprendizaje de conceptos relacionados con autenticación, criptografía y seguridad en aplicaciones web.
