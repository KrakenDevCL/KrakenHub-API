<h1 align="center">
  <br>
  krakenhubapi
  <br>
</h1>

<h4 align="center">Una API REST robusta para la gestión de foros, construida con <a href="http://spring.io/projects/spring-boot" target="_blank">Spring Boot 3</a>.</h4>

<p align="center">
  <a href="#características">Características</a> •
  <a href="#tecnologías">Tecnologías</a> •
  <a href="#instalación">Instalación</a> •
  <a href="#documentación">Documentación</a> •
  <a href="#autor">Autor</a>
</p>

---

## 🚀 Características

Esta API proporciona un backend completo para un sistema de foro, permitiendo:
*   **Gestión de Tópicos:** Crear, listar, detallar, actualizar y eliminar tópicos de discusión.
*   **Gestión de Respuestas:** Hilos de discusión con respuestas vinculadas a usuarios y tópicos.
*   **Autenticación Segura:** Sistema de login mediante JWT (JSON Web Tokens).
*   **Usuarios y Perfiles:** Registro de usuarios y gestión de roles (extensible).
*   **Validaciones:** Integridad de datos y validaciones de negocio personalizadas.
*   **Documentación Viva:** Interfaz Swagger/OpenAPI integrada.

## 🛠️ Tecnologías

Este proyecto utiliza las versiones más estables y modernas del ecosistema Java:

*   **[Java 17](https://www.oracle.com/java/)** - Lenguaje base.
*   **[Spring Boot 3.5.9](https://spring.io/projects/spring-boot)** - Framework principal.
*   **[Spring Security](https://spring.io/projects/spring-security)** - Seguridad y autenticación.
*   **[Auth0 Java JWT](https://github.com/auth0/java-jwt)** - Generación y validación de tokens.
*   **[Flyway](https://flywaydb.org/)** - Migraciones de base de datos.
*   **[MySQL](https://www.mysql.com/)** - Persistencia de datos.
*   **[SpringDoc OpenAPI](https://springdoc.org/)** - Documentación automática con Swagger.

## � Instalación

### Requisitos
*   Java JDK 17+
*   Maven 3.8+ (o usar wrapper)
*   MySQL Server corriendo

### Pasos

1.  **Clonar el repositorio**
    ```bash
    git clone https://github.com/KrakenDevCL/krakenhubapi.git
    cd krakenhubapi
    ```

2.  **Configurar Base de Datos**
    *   Crea una base de datos vacía en MySQL (ej: `krakenhub_db`).
    *   Edita `src/main/resources/application.properties`:
        ```properties
        spring.datasource.url=jdbc:mysql://localhost:3306/krakenhub_db
        spring.datasource.username=TU_USUARIO
        spring.datasource.password=TU_CONTRASEÑA
        ```

3.  **Ejecutar**
    ```bash
    ./mvnw spring-boot:run
    ```

## � Documentación

La API cuenta con documentación interactiva generada automáticamente.

### 🔹 Swagger UI
Una vez iniciada la aplicación, visita:
👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

Desde allí podrás visualizaar todos los endpoints, esquemas de datos y probar las peticiones directamente (incluye botón "Authorize" para el token).

## ✒️ Autor

*   **KrakenDevCL** - *Lead Developer*
