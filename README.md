# Banco API - Spring Boot

API REST para gestión de clientes y créditos bancarios desarrollada con Spring Boot.

---

# Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Swagger / OpenAPI
- Maven

---

# Funcionalidades

## Clientes
- Crear cliente
- Listar clientes
- Buscar cliente por ID
- Actualizar cliente
- Eliminar cliente

## Créditos
- Crear crédito
- Listar créditos
- Buscar crédito por ID
- Actualizar crédito
- Eliminar crédito

---

# Arquitectura

El proyecto está organizado usando arquitectura en capas:

```text
controller/
service/
repository/
entity/
exception/
```

---

# Base de datos

Relación entre entidades:

- Un cliente puede tener múltiples créditos
- Un crédito pertenece a un cliente

---

# Endpoints principales

## Clientes

```http
GET /clientes
POST /clientes
PUT /clientes/{id}
DELETE /clientes/{id}
```

## Créditos

```http
GET /creditos
POST /creditos
PUT /creditos/{id}
DELETE /creditos/{id}
```

---

# Swagger

Documentación disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# Capturas del proyecto

## Swagger UI

> ![Captura1](assets/captura1.png)

---

## Gestión de clientes

> ![Captura2](assets/captura2.png)
---

## Gestión de créditos

> ![Captura3](assets/captura3.png)

---

## Estructura del proyecto

> ![Captura3](assets/captura4.png)

---

# Cómo ejecutar el proyecto

## 1. Clonar repositorio

```bash
git clone https://github.com/GustavoAIG/banco-api-springboot.git
```

---

## 2. Crear base de datos

```sql
CREATE DATABASE banco_db;
```

---

## 3. Configurar application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banco_db
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

---

## 4. Ejecutar aplicación

```bash
mvn spring-boot:run
```

---

# Autor

## Gustavo Alonso Inga Tello

- LinkedIn: https://linkedin.com/in/gustavo-inga-tello
- GitHub: https://github.com/GustavoAIG