# Spring Boot REST API Demo

A simple Spring Boot application that demonstrates RESTful API design and implementation for a product management system.

## Features

- CRUD operations for managing products
- RESTful API endpoints
- In-memory data structure for storing products
- Data validation
- Unit tests for controllers

## Project Structure

```
RestAPI-Demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── demo/
│   │   │           └── restapi/
│   │   │               ├── controller/
│   │   │               │   └── ProductController.java
│   │   │               ├── model/
│   │   │               │   └── Product.java
│   │   │               ├── repository/
│   │   │               │   └── InMemoryProductRepository.java
│   │   │               ├── service/
│   │   │               │   └── ProductService.java
│   │   │               └── RestApiDemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── demo/
│                   └── restapi/
│                       └── controller/
│                           └── ProductControllerTest.java
└── pom.xml
```

## Prerequisites

- Java 17 or higher
- Maven 3.8.x or higher

## Getting Started

### Running the Application

1. Clone the repository
2. Build the project:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on port 8080.

### Accessing the API

Once the application is running, you can access the following endpoints:

- GET `/api/products` - Get all products
- GET `/api/products/{id}` - Get a specific product by ID
- POST `/api/products` - Create a new product
- PUT `/api/products/{id}` - Update an existing product
- DELETE `/api/products/{id}` - Delete a product

### In-Memory Data Structure

The application uses an in-memory data structure (ConcurrentHashMap) to store product data. The data is initialized with sample products when the application starts and persists only for the duration of the application running.

## Sample API Usage

### Get All Products

```
GET http://localhost:8080/api/products
```

### Get Product by ID

```
GET http://localhost:8080/api/products/1
```

### Create New Product

```
POST http://localhost:8080/api/products
Content-Type: application/json

{
    "name": "Monitor",
    "description": "32-inch curved gaming monitor",
    "price": 349.99,
    "quantity": 5
}
```

### Update Product

```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
    "name": "Laptop",
    "description": "Updated description",
    "price": 1199.99,
    "quantity": 8
}
```

### Delete Product

```
DELETE http://localhost:8080/api/products/3
```

## Running Tests

```bash
mvn test
```

## Technologies Used

- Spring Boot 3.2.0
- In-memory data structures (ConcurrentHashMap)
- JUnit 5
- Maven
