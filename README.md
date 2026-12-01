

# 🛒 E-commerce Order & Inventory Management System

A **Java Spring Boot REST API** for managing customers and products, built using **Spring Boot, Spring Data JPA, Hibernate, and MySQL**.

This project aims to develop the backend of an e-commerce application by implementing RESTful APIs, database operations, input validation, DTO-based data transfer, and centralized exception handling.

The application is being developed incrementally, with order management and JPA entity relationships planned for upcoming development phases.

## 🚀 Tech Stack

- **Language:** Java 21
- **Backend Framework:** Spring Boot
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Database:** MySQL
- **API:** RESTful APIs
- **Validation:** Jakarta Bean Validation
- **Build Tool:** Maven
- **API Testing:** Postman

## ✨ Features Implemented

### 1. Customer Management

- Create a new customer.
- Retrieve all customers.
- Retrieve customer by ID.
- Update customer details.
- Delete a customer.
- Duplicate email checking.

### 2. Product Management

- Add new products.
- Retrieve all products.
- Retrieve product by ID.
- Update product details.
- Delete products.
- Validate product details such as price and stock quantity.

### 3. Backend Architecture

- Layered architecture using Controller, Service, and Repository.
- DTO pattern for request and response handling.
- Separate request and response DTOs.
- Mapper classes for DTO and Entity conversion.
- Bean Validation for incoming requests.
- Global Exception Handling using `@RestControllerAdvice`.
- Custom exceptions for resource not found and duplicate resources.
- Centralized validation error handling.

## 📂 Project Structure

```text
src/main/java/
│
├── controller/
│   ├── CustomerController.java
│   └── ProductController.java
│
├── service/
│
├── repository/
│
├── entity/
│
├── dto/
│
├── mapper/
│
└── exception/
```

## 🔗 REST API Endpoints

### Customer APIs

| Method | Endpoint              | Description        |
| ------ | --------------------- | ------------------ |
| GET    | `/api/customers`      | Get all customers  |
| GET    | `/api/customers/{id}` | Get customer by ID |
| POST   | `/api/customers`      | Create customer    |
| PUT    | `/api/customers/{id}` | Update customer    |
| DELETE | `/api/customers/{id}` | Delete customer    |

### Product APIs

| Method | Endpoint             | Description       |
| ------ | -------------------- | ----------------- |
| GET    | `/api/products`      | Get all products  |
| GET    | `/api/products/{id}` | Get product by ID |
| POST   | `/api/products`      | Create product    |
| PUT    | `/api/products/{id}` | Update product    |
| DELETE | `/api/products/{id}` | Delete product    |

## ⚙️ Getting Started

### Prerequisites

- Java 21 or later
- MySQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/rasbihari86/E-commerce-Order-Inventory-Management-System.git
```

### 2. Create MySQL Database

```sql
CREATE DATABASE ecommerce_db;
```

### 3. Configure Database

Copy `application.properties.example` to `application.properties`.

Configure your database credentials using environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `PORT`

Avoid committing database credentials to GitHub.

### 4. Run the Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application runs at:

`http://localhost:8080`

## 🧪 API Testing

The REST APIs can be tested using Postman.

- Send POST and PUT requests with JSON bodies.
- Verify successful CRUD operations.
- Test validation errors using invalid input.
- Test global exception handling for invalid resource IDs and duplicate emails.

## 🛠️ Future Enhancements

The following features are planned for upcoming development phases:

- [ ] Implement JPA entity relationships.
- [ ] Customer and Order relationship (`@OneToMany` / `@ManyToOne`).
- [ ] Order and OrderItem relationship.
- [ ] Product and OrderItem relationship.
- [ ] Order placement and order management.
- [ ] Automatic inventory deduction when an order is placed.
- [ ] Restore inventory when an order is cancelled.
- [ ] Additional business validations and testing.

### 📌 Note on JPA Relationships

JPA entity relationships are **not implemented in the current version**. They will be introduced in a later phase when the Order Management module is developed.

The planned implementation will include appropriate relationships such as `@OneToMany`, `@ManyToOne`, and other JPA mappings to establish associations between customers, orders, order items, and products.

## 👨‍💻 Author

**Rasbihari**

GitHub: [@rasbihari86](https://github.com/rasbihari86)

---

⭐ If you find this project interesting, feel free to explore the repository!
