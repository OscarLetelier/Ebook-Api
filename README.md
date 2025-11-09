# API de Gestión de Libros

Este es un proyecto de ejemplo de Spring Boot que expone una API RESTful para la gestión de libros electrónicos (e-books).

Incluye operaciones CRUD básicas
y documentación interactiva generada automáticamente con OpenAPI (Swagger).

---

## Tecnologías Utilizadas

* **Java 21**
* **Spring Boot 3.x**
* **Spring Web:** Para la creación de controladores RESTful.
* **Spring Data JPA:** Para la persistencia de datos.
* **H2 Database:** Base de datos en memoria para desarrollo y pruebas.
* **Springdoc OpenAPI (Swagger):** Para la generación de documentación interactiva de la API.
* **Lombok:** Para reducir el código repetitivo (getters, setters, etc.).
* **Maven:** Como gestor de dependencias y construcción.

---

## Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

* JDK 21 o superior.
* Maven 3.x o superior.

---

## Instalación y Ejecución

1.  Clona este repositorio (o asegúrate de estar en el directorio raíz del proyecto).
2.  Abre una terminal en el directorio raíz.
3.  Ejecuta el siguiente comando de Maven para iniciar la aplicación:

    ```bash
    mvn spring-boot:run
    ```

4.  La aplicación se iniciará y estará escuchando en el puerto `8080`.

---

## Cómo Interactuar con la API

Una vez que la aplicación esté en ejecución, puedes interactuar con ella de dos maneras principales:

### 1. Documentación Interactiva (Swagger UI)

Esta es la forma recomendada de probar la API. Springdoc  
genera una página web donde puedes ver todos los *endpoints* y probarlos directamente desde tu navegador.

Nota: Dependencia Swagger Deprecada.


* **URL:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)


### 2. Consola de la Base de Datos H2

Si deseas verificar los datos directamente en la base de datos, se puede acceder a la consola H2.

* **URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**Importante:** Se deben utiliza las siguientes credenciales configuradas en nuestro archivo `application.properties`

* **JDBC URL:** `jdbc:h2:mem:ebooksdb`
* **User Name:** `sa`
* **Password:** `password`

---

## Endpoints de la API

La base para todos los endpoints es `/api/v1/libros`.

| Método HTTP | Ruta | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/libros` | Obtiene la lista de todos los libros. |
| `GET` | `/api/v1/libros/{id}` | Obtiene un libro específico por su ID. |
| `POST` | `/api/v1/libros` | Crea un nuevo libro. (El JSON del libro va en el *body*). |
| `PUT` | `/api/v1/libros/{id}` | Actualiza un libro existente por su ID. (El JSON con los cambios va en el *body*). |
| `DELETE` | `/api/v1/libros/{id}` | Elimina un libro por su ID. |