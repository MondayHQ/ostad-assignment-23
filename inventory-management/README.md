# Inventory Management System

A Spring Boot-based REST API for managing product inventory, including stock tracking and quantity updates.

## Features

- **Product Management**: Create and retrieve products.
- **Stock Tracking**: Check current stock levels for products.
- **Quantity Updates**: Increment or decrement product quantities.
- **Validation**: Input validation for product details and quantities.
- **Error Handling**: Custom exceptions for product not found and insufficient stock.

## Technologies Used

- **Java 21+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL**
- **Lombok**
- **Jakarta Validation**
- **Maven**

## Getting Started

### Prerequisites

- JDK 21 or higher
- PostgreSQL database
- Maven (optional, wrapper provided)

### Database Configuration

Update `src/main/resources/application.yaml` with your PostgreSQL credentials:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/inventory
    username: your_username
    password: your_password
```

### Running the Application

1. Clone the repository.
2. Navigate to the `inventory-management` directory.
3. Run the application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

The server will start on `http://localhost:8080` (default Spring Boot port).

## API Endpoints

### Products

#### 1. Create Product
- **URL**: `POST /api/products`
- **Body**:
  ```json
  {
    "name": "Product Name",
    "quantity": 10
  }
  ```
- **Response**: `201 Created`

#### 2. Get All Products
- **URL**: `GET /api/products`
- **Response**: `200 OK` (List of products)

#### 3. Get Product by ID
- **URL**: `GET /api/products/{id}`
- **Response**: `200 OK`

### Stock & Quantity

#### 4. Get Stock level
- **URL**: `GET /api/products/stock/{id}`
- **Response**: `200 OK` (Integer value)

#### 5. Update Quantity
- **URL**: `POST /api/products/quantity?action={action}`
- **Query Params**: `action` (values: `add` or `remove`)
- **Body**:
  ```json
  {
    "id": 1,
    "quantity": 5
  }
  ```
- **Response**: `200 OK`

## Project Structure

- `controllers`: REST controllers for handling requests.
- `services`: Business logic layer.
- `repositories`: Data access layer (Spring Data JPA).
- `models`: Entity classes.
- `dto`: Data Transfer Objects for requests and responses.
- `exceptions`: Custom exception handling.
- `enums`: Enumerations used in the project.
