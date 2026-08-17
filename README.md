# Product Service

Microservicio de gestión de productos con arquitectura hexagonal para la tienda en línea.

## Arquitectura

Este servicio implementa la arquitectura hexagonal (Ports and Adapters):

- **Domain Layer**: Contiene la lógica de negocio pura
  - Model: Entidades de dominio
  - Port: Interfaces de entrada (casos de uso) y salida (repositorios)
  - Service: Servicios de dominio

- **Application Layer**: Coordina los casos de uso
  - DTO: Data Transfer Objects
  - Mapper: Conversión entre capas
  - Service: Servicios de aplicación

- **Infrastructure Layer**: Implementaciones concretas
  - Adapter: Adaptadores de entrada (REST) y salida (DynamoDB)
  - Config: Configuración Spring
  - Repository: Implementaciones de repositorios

- **Presentation Layer**: Exposición de APIs
  - Rest: Controladores REST

## Tecnologías

- Java 21
- Spring Boot 3.2.0
- Spring Cloud (Eureka Client)
- AWS DynamoDB
- Lombok
- MapStruct
- Maven

## Configuración

El servicio se configura en `src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: product-service

server:
  port: 8081

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/

aws:
  region: us-east-1
  dynamodb:
    endpoint: http://localhost:8000
    table-name: products
```

## API Endpoints

- `POST /api/products` - Crear producto
- `GET /api/products/{id}` - Obtener producto por ID
- `GET /api/products` - Obtener todos los productos
- `GET /api/products/category/{category}` - Obtener productos por categoría
- `GET /api/products/search?term={term}` - Buscar productos
- `PUT /api/products/{id}` - Actualizar producto
- `DELETE /api/products/{id}` - Eliminar producto

## Ejecución

```bash
mvn spring-boot:run
```

## Requisitos previos

- DynamoDB local corriendo en puerto 8000
- Eureka Server corriendo en puerto 8761