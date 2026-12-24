# TechLab E-Commerce REST API

API RESTful desarrollada con **Java 21** y **Spring Boot** para la gestión de productos y pedidos de un e-commerce. Implementa una arquitectura en capas con DTOs, manejo transaccional de stock y gestión global de excepciones.

## Características

- **Gestión de Productos (CRUD):** Crear, listar, actualizar, eliminar y buscar productos por nombre o por ID.
- **Gestión de Pedidos:** Creación de pedidos mediante DTOs con cálculo automático del total y descuento de stock en tiempo real.
- **Integridad Transaccional:** La creación de pedidos se ejecuta dentro de un bloque `@Transactional`, evitando descuentos parciales de stock si ocurre un error en la validación.
- **Manejo Global de Excepciones:** `@RestControllerAdvice` centralizado que devuelve respuestas de error estructuradas en JSON (`400 Bad Request`, `404 Not Found`) ante recursos inexistentes, datos inválidos o falta de stock.
- **Base de Datos en Memoria:** Base de datos H2 preconfigurada con consola web habilitada para pruebas e inspección rápida.

## Tecnologías

- **Java 21**
- **Spring Boot** (Spring Web, Spring Data JPA)
- **H2 Database** (en memoria)
- **Maven**
- **Lombok**

## Arquitectura

El proyecto sigue el patrón estándar **Controller → Service → Repository**:

```text
src/main/java/com/jeremiasdiaz/techlab_api/
├── controller/   # Endpoints REST (ProductController, OrderController)
├── dto/          # Payloads de entrada (OrderRequest, OrderItemRequest)
├── entity/       # Entidades JPA (Product, Order, OrderItem)
├── exception/    # Excepciones personalizadas y GlobalExceptionHandler
├── repository/   # Repositorios de Spring Data JPA
└── service/      # Lógica de negocio y gestión de transacciones
```
