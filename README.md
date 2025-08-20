# Foro-Hub---ALURA-ONE
Vamos a realizar la creación de una API REST usando Spring replicando una plataforma de foro a nivel backend. 

![Portada](src/assets/ForoHub.png)

***ForoHub - Versión 1.0***

## Descripción General

ForoHub es una plataforma desarrollada en Java con Spring Boot que permite gestionar usuarios, cursos, temas y respuestas en un entorno educativo.  
Este proyecto implementa autenticación con JWT, seguridad con Spring Security y documentación de API con Swagger, estableciendo la base para un sistema robusto de foros.

---

## Estructura del Proyecto

```plaintext
ForoHub - ALURA ONE/
│
├── .idea/                             # Archivos de configuración del IDE
├── path/                              # Configuración de rutas o scripts
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/desafio/forohub/
│   │   │       ├── controller/       # Controladores REST
│   │   │       ├── domain/           # Entidades y modelos de dominio
│   │   │       ├── infra/            # Infraestructura (DB, errores, seguridad, Swagger)
│   │   │       │   ├── errors/       # Manejo de errores
│   │   │       │   ├── security/     # Seguridad y JWT
│   │   │       │   │   └── dto/      # Objetos de transferencia de datos
│   │   │       │   ├── service/      # Lógica de negocio
│   │   │       │   └── springdoc/    # Configuración Swagger / OpenAPI
│   │   │       └── ForoHubApplication.java  # Clase principal de Spring Boot
│   │   └── resources/
│   │       ├── db.migration/         # Scripts de migración de base de datos
│   │       └── application.properties # Configuración de la aplicación
│   └── test/
│       └── java/com/desafio/forohub/
│           └── ForoHubApplicationTests.java
├── target/                             # Archivos compilados y build
├── .gitignore                          # Archivos y carpetas ignoradas en Git
├── .gitattributes
├── mvnw / mvnw.cmd                      # Wrapper de Maven
├── pom.xml                              # Dependencias del proyecto
└── README.md                            # Documentación del proyecto
                     
````

---

## Características Principales (v1.0)

| Funcionalidad                               | Estado |
|--------------------------------------------|--------|
| Autenticación y autorización con JWT       | ✔️     |
| Gestión de usuarios                         | ✔️     |
| Creación y visualización de temas           | ✔️     |
| Publicación de respuestas en temas          | ✔️     |
| Asociación de cursos con temas y categorías| ✔️     |
| Documentación de API con Swagger            | ✔️     |
| Seguridad con roles y permisos              | ✔️     |
---

##  Tecnologías Utilizadas

- Java 17+ 
- Spring Boot 
- Spring Security + JWT 
- Spring Data JPA / Hibernate 
- MySQL 
- SpringDoc OpenAPI (Swagger)
- Maven 
- IDE: IntelliJ IDEA (u otro compatible con Java)

---

##  Uso


1. **Clonar el repositorio:**

```bash

  git clone https://github.com/fernando-alma/Foro-Hub---ALURA-ONE.git

```

2. **Configurar la base de datos (MySQL):**

```

spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

```


3. **Compilar y ejecutar la aplicación:**


```bash

mvn clean install
mvn spring-boot:run

```

4. **Acceder a la documentación de la API en:**

```bash

http://localhost:8080/swagger-ui.html

```

## Endpoints Principales

| Método | Endpoint       | Descripción                     |
|--------|----------------|---------------------------------|
| POST   | /auth/login    | Autenticar un usuario.          |
| GET    | /users         | Obtener lista de usuarios.      |
| GET    | /topics        | Listar todos los temas.         |
| POST   | /topics        | Crear un nuevo tema.            |
| GET    | /courses       | Listar todos los cursos.        |
| POST   | /responses     | Publicar una respuesta en un tema. |


##  Licencia

Este proyecto es para uso personal y educativo.

---

##  Autor

**Alma Dileo Fernando Gonzalo**
Desarrollador Fullstack.

Contacto: \  [LinkedIn](https://www.linkedin.com/in/fernando-alma/) | [GitHub](https://github.com/fernando-alma)

---





