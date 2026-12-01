# E-commerce Order and Inventory Management System

A Spring Boot REST API for customer and product management, backed by MySQL.

## Requirements

- Java 21 or later
- MySQL

## Run locally

1. Create a MySQL database named `ecommerce_db`.
2. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`.
3. Set `DB_PASSWORD` to your MySQL password. You can also override `DB_URL`, `DB_USERNAME`, and `PORT` with environment variables.
4. Start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080` by default.

## Endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/api/customers` | List customers |
| GET | `/api/customers/{id}` | Get a customer |
| POST | `/api/customers` | Create a customer |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |
| GET | `/api/products` | List products |
| GET | `/api/products/{id}` | Get a product |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

POST and PUT requests use JSON bodies. Customer fields are `name`, `email`, and `phone`; product fields are `name`, `description`, `price`, `stockQuantity`, and `active`.

## Check the project

```powershell
.\mvnw.cmd verify
```
