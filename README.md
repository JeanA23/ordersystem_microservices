# Order System — Microservices Architecture

A microservices-based order management system built with **Spring Boot** and **Spring Cloud**. The project demonstrates a clean microservices architecture with service discovery, API routing, and independent data persistence per service.

---

## Architecture Overview

```
                        ┌─────────────────┐
                        │   API Gateway   │
                        │   (port 8080)   │
                        └────────┬────────┘
                                 │
               ┌─────────────────┼─────────────────┐
               │                                   │
    ┌──────────▼──────────┐           ┌────────────▼────────────┐
    │    Order Service    │           │   Inventory Service     │
    │    (port 8081)      │           │     (port 8082)         │
    │    MySQL Database   │           │    MongoDB Database      │
    └─────────────────────┘           └─────────────────────────┘
               │                                   │
               └─────────────────┬─────────────────┘
                                 │
                    ┌────────────▼────────────┐
                    │     Eureka Server       │
                    │   (port 8761)           │
                    └─────────────────────────┘
```

The system is composed of 4 modules:

| Module | Role | Port |
|---|---|---|
| `eureka-server` | Service discovery & registry | 8761 |
| `api-gateway` | Unified entry point, load balancing | 8080 |
| `order-service` | Manages orders (MySQL) | 8081 |
| `inventory-service` | Manages inventory (MongoDB) | 8082 |

---

## Prerequisites

- **JDK** 17+
- **Maven** 3.8+
- **MySQL** (for the Order Service)
- **MongoDB** (for the Inventory Service)

---

## Configuration

### Order Service — `application.properties`

```properties
server.port=8081
spring.application.name=order-service

spring.datasource.url=jdbc:mysql://localhost:3306/orderservice
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

### Inventory Service — `application.properties`

```properties
server.port=8082
spring.application.name=inventory-service

spring.data.mongodb.uri=mongodb://localhost:27017/inventoryservice

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

### Eureka Server — `application.properties`

```properties
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

### API Gateway — `application.yml`

```yaml
server:
  port: 8080

spring:
  application:
    name: api-gateway
  cloud:
    gateway:
      routes:
        - id: order-service
          uri: lb://order-service
          predicates:
            - Path=/api/orders/**
        - id: inventory-service
          uri: lb://inventory-service
          predicates:
            - Path=/api/inventory/**

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

---

## Running the Application

Start the services **in this order**:

```bash
# 1. Eureka Server
cd eureka-server
mvn spring-boot:run

# 2. Order Service
cd order-service
mvn spring-boot:run

# 3. Inventory Service
cd inventory-service
mvn spring-boot:run

# 4. API Gateway
cd api-gateway
mvn spring-boot:run
```

Once all services are up, the Eureka dashboard is available at: [http://localhost:8761](http://localhost:8761)

---

## API Endpoints

All requests go through the API Gateway on port `8080`.

### Orders

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/orders` | Get all orders |
| `GET` | `/api/orders/{id}` | Get an order by ID |
| `POST` | `/api/orders` | Create a new order |
| `DELETE` | `/api/orders/{id}` | Delete an order |

**Example — Create Order:**
```json
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "product": "Laptop",
  "quantity": 2,
  "price": 999.99
}
```

### Inventory

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/inventory` | Get all inventory items |
| `GET` | `/api/inventory/{id}` | Get an item by ID |
| `POST` | `/api/inventory` | Create a new inventory item |
| `DELETE` | `/api/inventory/{id}` | Delete an inventory item |

**Example — Create Inventory Item:**
```json
POST http://localhost:8080/api/inventory
Content-Type: application/json

{
  "product": "Laptop",
  "quantity": 50
}
```

---

## Data Models

### Order (MySQL)

| Field | Type | Description |
|---|---|---|
| `id` | `Long` | Auto-generated primary key |
| `product` | `String` | Product name |
| `quantity` | `int` | Quantity ordered |
| `price` | `double` | Unit price |

### InventoryItem (MongoDB)

| Field | Type | Description |
|---|---|---|
| `id` | `String` | MongoDB document ID |
| `product` | `String` | Product name |
| `quantity` | `int` | Available stock |

---

## Tech Stack

- **Java 17**
- **Spring Boot 2.5.7**
- **Spring Cloud Netflix Eureka** — service discovery
- **Spring Cloud Gateway** — API gateway & load balancing
- **Spring Data JPA** — ORM for MySQL
- **Spring Data MongoDB** — NoSQL persistence
- **Lombok** — boilerplate reduction
- **Maven** — build tool

---

## Project Structure

```
ordersystem_microservices/
├── api-gateway/
│   └── src/main/
│       ├── java/com/ordersystem/apigateway/
│       │   └── ApiGatewayApplication.java
│       └── resources/
│           └── application.yml
├── eureka-server/
│   └── src/main/
│       ├── java/com/ordersystem/eurekaserver/
│       │   └── EurekaServerApplication.java
│       └── resources/
│           └── application.properties
├── order-service/
│   └── src/main/java/com/ordersystem/orderservice/
│       ├── controller/OrderController.java
│       ├── model/Order.java
│       ├── repository/OrderRepository.java
│       └── service/OrderService.java
└── inventory-service/
    └── src/main/java/com/ordersystem/inventoryservice/
        ├── controller/InventoryController.java
        ├── model/InventoryItem.java
        ├── repository/InventoryRepository.java
        └── service/InventoryService.java
```
