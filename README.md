# Product Catalog API

A Spring Boot REST API application for managing product catalogs with categories. The application provides complete CRUD operations, pagination, searching, image upload, CSV export, validation, exception handling, Swagger documentation, and unit testing.

---

## 🚀 Features

- Product Management
    - Create Product
    - Update Product
    - Delete Product
    - Get Product by ID
    - Get All Products

- Category Management
    - Create Category
    - Update Category
    - Delete Category
    - Get Category by ID
    - Get All Categories

- Search Products by Name

- Get Products by Category

- Pagination & Sorting

- Image Upload for Products

- Export Products to CSV

- Bean Validation

- Global Exception Handling

- Swagger/OpenAPI Documentation

- Layered Architecture

- DTO Mapping using ModelMapper

- Unit Testing using JUnit 5 & Mockito

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- ModelMapper
- Lombok
- Maven
- Swagger (SpringDoc OpenAPI)
- JUnit 5
- Mockito

---

## 📁 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.example.product_catalog_api
│   │       ├── config
│   │       ├── constants
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── filter
│   │       ├── interceptor
│   │       ├── mapper
│   │       ├── repository
│   │       ├── service
│   │       ├── util
│   │       └── validation
│   └── resources
│
└── test
    ├── controller
    ├── service
    ├── repository
    ├── exception
    └── util
```

---

## 🗄️ Database Configuration

Create a MySQL database named:

```
product_catalog_db
```

Update the database configuration inside:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_catalog_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=Sanjeev@100996

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Running the Application

Clone the repository

```bash
git clone https://github.com/your-username/product-catalog-api.git
```

Go to project directory

```bash
cd product-catalog-api
```

Run the application

```bash
mvn spring-boot:run
```

Application will start on

```
http://localhost:8080
```

---

## 📖 Swagger API Documentation

After starting the application, open:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive documentation for testing all REST endpoints.

---

## 📌 REST APIs

### Category APIs

| Method | Endpoint | Description |
|----------|---------------------------------|----------------|
| POST | /v1/categories | Create Category |
| GET | /v1/categories | Get All Categories |
| GET | /v1/categories/{id} | Get Category by ID |
| PUT | /v1/categories/{id} | Update Category |
| DELETE | /v1/categories/{id} | Delete Category |

---

### Product APIs

| Method | Endpoint | Description |
|----------|------------------------------------------|---------------------------|
| POST | /v1/products | Create Product |
| GET | /v1/products | Get All Products |
| GET | /v1/products/{id} | Get Product by ID |
| PUT | /v1/products/{id} | Update Product |
| DELETE | /v1/products/{id} | Delete Product |
| GET | /v1/products/search | Search Products |
| GET | /v1/products/category/{name} | Get Products by Category |
| POST | /v1/products/{id}/image | Upload Product Image |
| GET | /v1/products/download/csv | Download Products CSV |

---

## 📦 Sample Product Request

```json
{
  "name": "Apple iPhone 16 Pro",
  "description": "Apple iPhone 16 Pro 256GB",
  "price": 999.00,
  "quantity": 15,
  "imageUrl": "iphone16pro.jpg",
  "categoryId": 1
}
```

---

## ✅ Validation

The application validates incoming requests using Bean Validation.

Examples:

- Product name cannot be empty
- Price must be greater than zero
- Quantity must be greater than zero
- Category ID is mandatory

---

## ⚠️ Exception Handling

Global Exception Handling is implemented using `@RestControllerAdvice`.

Handles:

- Resource Not Found
- Duplicate Resource
- Validation Errors
- Runtime Exceptions
- Internal Server Errors

---

## 📄 CSV Export

Export all products as a downloadable CSV file.

Endpoint:

```
GET /v1/products/download/csv
```

---

## 🖼️ Product Image Upload

Upload product images using Multipart File.

Endpoint:

```
POST /v1/products/{id}/image
```

Supported formats:

- JPG
- JPEG
- PNG
- GIF

---

## 🔍 Search

Search products by product name.

Example:

```
GET /v1/products/search?keyword=iphone
```

---

## 📑 Pagination

Retrieve paginated products.

Example:

```
GET /v1/products?page=0&size=10&sort=name,asc
```

---

## 🧪 Unit Testing

Unit tests are implemented for:

- Controllers
- Services
- Repositories
- Utility Classes
- Exception Handlers

Frameworks used:

- JUnit 5
- Mockito

---

## 📌 Future Enhancements

- JWT Authentication
- Role Based Authorization
- Docker Support
- Redis Caching
- Product Ratings & Reviews
- Cloud Image Storage
- Audit Logging
- CI/CD Pipeline

---

## 👨‍💻 Author

**Sanjeev R**

---

## 📄 License

This project is developed for learning and demonstration purposes.