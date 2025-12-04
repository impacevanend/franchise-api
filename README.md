# Franchise API

Bienvenido a la solución de la prueba técnica para Backend Developer. Este proyecto es una API REST robusta diseñada para gestionar la estructura jerárquica de franquicias, sus sucursales y el inventario de productos.

El objetivo principal fue entregar una aplicación lista para producción, fácil de desplegar y con una arquitectura limpia que facilite su mantenimiento.

## Tecnologías y Herramientas

He utilizado un stack moderno y estándar en la industria:

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.3.5
* **Base de Datos:** MongoDB (NoSQL)
* **Contenerización:** Docker & Docker Compose
* **Documentación:** OpenAPI (Swagger UI)
* **Testing:** JUnit 5 & Mockito

---

## Arquitectura del Proyecto

Para garantizar la escalabilidad y el orden, el código sigue una **Arquitectura en Capas (Layered Architecture)**, separando claramente las responsabilidades:

1.  **Controller (`/controller`):** Maneja las peticiones HTTP y valida los datos de entrada (DTOs).
2.  **Service (`/service`):** Contiene toda la lógica de negocio: validaciones de existencia, algoritmo de cálculo de stock mayor,etc.
3.  **Repository (`/repository`):** Interfaz de comunicación con la base de datos MongoDB.
4.  **Domain (`/model`):** Representación de los datos (Franquicia, Sucursal, Producto).

**¿Por qué estas decisiones técnicas?**
* **MongoDB:** La estructura de datos: Una franquicia -> tiene sucursales -> tienen productos, se adapta naturalmente al formato de documentos JSON de Mongo, ofreciendo más flexibilidad que un modelo relacional rígido.
* **Docker:** Decidí "dockerizar" todo el entorno (App + Base de Datos) para eliminar el clásico problema de *"en mi máquina funciona"* y facilitar la revisión técnica sin instalaciones complejas.

---

## Cómo ejecutar el proyecto

Para evitar conflictos de entorno y bases de datos locales, la solución está completamente dockerizada.

### Prerrequisitos
* Tener **Docker Desktop** instalado y corriendo.
* Tener **Java 17** y **Maven** instalados (opcional si usas solo Docker, pero recomendado).

### Pasos de Despliegue

1.  **Generar el artefacto (JAR):**
    Abre una terminal en la raíz del proyecto y ejecuta:
    ```bash
    mvn clean package -DskipTests
    ```

2.  **Levantar la infraestructura:**
    Una vez generado el JAR, despliega los contenedores (App + MongoDB):
    ```bash
    docker-compose up --build
    ```

3.  **Probar la aplicación:**
    Cuando veas el log de inicio en la terminal (logo de Spring), accede a la documentación interactiva:
    http://localhost:8080/swagger-ui.html

---

## Ejecución de Pruebas Unitarias

El proyecto incluye pruebas unitarias para validar la lógica de negocio crítica (especialmente el cálculo del producto con mayor stock).

Para ejecutar los tests, usa el siguiente comando en una terminal nueva:

```bash
mvn test