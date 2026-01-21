# KrakenHub API

Una API REST robusta desarrollada con Spring Boot 3 para la gestión de un foro, que implementa un CRUD base y seguridad avanzada.

## 🚀 Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación principal.
- **Spring Boot 3.5.9**: Framework base para el desarrollo.
- **Spring Data JPA**: Para la persistencia de datos.
- **Spring Security**: Implementación de seguridad y autenticación.
- **MySQL**: Base de datos relacional.
- **Flyway**: Control de versiones y migraciones de la base de datos.
- **Lombok**: Reducción de código repetitivo.
- **Maven**: Gestor de dependencias y construcción del proyecto.

## 📋 Requisitos Previos

- Java JDK 17 o superior instalado.
- Maven 3.8+ instalado (o usar el `mvnw` incluido).
- Servidor MySQL en ejecución.

## 🔧 Configuración e Instalación

1.  **Clonar el repositorio:**

    ```bash
    git clone https://github.com/KrakenDevCL/krakenhubapi.git
    cd krakenhubapi
    ```

2.  **Configurar la base de datos:**
    - Crea una base de datos en MySQL llamada `krakenhub_db` (o el nombre que prefieras).
    - Actualiza el archivo `src/main/resources/application.properties` con tus credenciales:
      ```properties
      spring.datasource.url=jdbc:mysql://localhost:3306/nombre_tu_db
      spring.datasource.username=tu_usuario
      spring.datasource.password=tu_contraseña
      ```

3.  **Ejecutar la aplicación:**
    ```bash
    ./mvnw spring-boot:run
    ```

## 🛠️ Estructura del Proyecto

El proyecto sigue una estructura estándar de Spring Boot:

- `src/main/java`: Contiene el código fuente organizado por paquetes (entities, repositories, controllers, services).
- `src/main/resources`: Archivos de configuración y migraciones de Flyway.

## ✒️ Autor

- **KrakenDevCL** - _Desarrollo Inicial_
