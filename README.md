# 🚀 Spring Boot CRUD API# 🚀 Spring Boot CRUD API



Simple REST API with CRUD operations, pagination, and Swagger documentation.Simple REST API with CRUD operations, pagination, and Swagger documentation.



## ✨ Features## ✨ Features



- ✅ CRUD Operations (Create, Read, Update, Delete)- ✅ CRUD Operations (Create, Read, Update, Delete)

- ✅ Pagination & Sorting- ✅ Pagination & Sorting

- ✅ Swagger UI Documentation- ✅ Swagger UI Documentation

- ✅ H2 In-Memory Database- ✅ H2 In-Memory Database

- ✅ Input Validation- ✅ Input Validation



## 🛠️ Tech Stack## 🛠️ Tech Stack



- Java 17- **Java 17**

- Spring Boot 3.2.0- **Spring Boot 3.2.0**

- Spring Data JPA- **Spring Data JPA**

- H2 Database- **H2 Database**

- Springdoc OpenAPI (Swagger)- **Springdoc OpenAPI (Swagger)**

- Lombok- **Lombok**



## 🚀 Quick Start## � Quick Start



### Prerequisites### Prerequisites

- Java 17 or higher

- Java 17 or higher- Maven 3.x

- Maven 3.x

### Run the Application

### Run the Application

```bash

```bash# Clone and navigate to the project

# Build and runcd spring-boot-crud-api

mvn clean spring-boot:run

```# Run with Maven

mvn spring-boot:run

### Access the Application

# Or build and run the JAR

- **Swagger UI:** <http://localhost:8080/swagger-ui.html>mvn clean package

- **API Docs:** <http://localhost:8080/v3/api-docs>java -jar target/spring-boot-crud-api-1.0.0.jar

- **H2 Console:** <http://localhost:8080/h2-console>│   ├── dto/

│   │   └── ProductDTO.java              # Data Transfer Object

### H2 Database Connection│   ├── entity/

│   │   └── Product.java                 # JPA Entity

- **JDBC URL:** `jdbc:h2:mem:productdb`│   ├── exception/

- **Username:** `sa`│   │   ├── ErrorResponse.java           # Error response structure

- **Password:** *(leave empty)*│   │   ├── GlobalExceptionHandler.java  # Global exception handler

│   │   └── ResourceNotFoundException.java

## 📡 API Endpoints│   ├── repository/

│   │   └── ProductRepository.java       # JPA Repository

### Base URL│   └── service/

│       ├── ProductService.java          # Service interface

```text│       └── ProductServiceImpl.java      # Service implementation

http://localhost:8080/api/products├── src/main/resources/

```│   ├── application.yml                  # Application configuration

│   └── data.sql                         # Sample data initialization

### Operations└── pom.xml                              # Maven dependencies

```

| Method | Endpoint | Description |

|--------|----------|-------------|## 🚀 Getting Started

| POST | `/api/products` | Create a new product |

| GET | `/api/products/{id}` | Get product by ID |### Prerequisites

| GET | `/api/products` | Get all products (with pagination) |

| PUT | `/api/products/{id}` | Update product |- **Java 17** or higher

| DELETE | `/api/products/{id}` | Delete product |- **Maven 3.6+**



## 📄 Pagination### Installation & Running



### Query Parameters1. **Clone or navigate to the project directory:**

   ```bash

| Parameter | Default | Description |   cd code/spring-boot-crud-api

|-----------|---------|-------------|   ```

| `page` | 0 | Page number (0-indexed) |

| `size` | 10 | Items per page |2. **Build the project:**

| `sort` | `id,asc` | Sort field and direction |   ```bash

   mvn clean install

### Examples   ```



```bash3. **Run the application:**

# Get first page with 10 items   ```bash

GET /api/products?page=0&size=10   mvn spring-boot:run

   ```

# Sort by price descending

GET /api/products?sort=price,desc4. **Access the application:**

   - **Swagger UI:** http://localhost:8080/swagger-ui.html

# Sort by name ascending   - **API Docs (JSON):** http://localhost:8080/v3/api-docs

GET /api/products?sort=name,asc   - **H2 Console:** http://localhost:8080/h2-console

```

### H2 Database Connection

## 💡 Example Requests

When accessing H2 Console, use these credentials:

### Create Product- **JDBC URL:** `jdbc:h2:mem:productdb`

- **Username:** `sa`

```bash- **Password:** *(leave empty)*

curl -X POST http://localhost:8080/api/products \

  -H "Content-Type: application/json" \## 📚 API Documentation

  -d '{

    "name": "Laptop",The API is fully documented using OpenAPI 3.0 specification. Once the application is running, visit:

    "description": "High-performance laptop",

    "price": 999.99🔗 **http://localhost:8080/swagger-ui.html**

  }'

```The Swagger UI provides:

- Interactive API testing interface

### Get All Products (Paginated)- Detailed request/response schemas

- Example payloads

```bash- Parameter descriptions

curl -X GET "http://localhost:8080/api/products?page=0&size=5"

```## 🔌 API Endpoints



### Get Product by ID### Base URL

```

```bashhttp://localhost:8080/api/products

curl -X GET http://localhost:8080/api/products/1```

```

### Endpoints Overview

### Update Product

| Method | Endpoint | Description | Response Code |

```bash|--------|----------|-------------|---------------|

curl -X PUT http://localhost:8080/api/products/1 \| POST | `/api/products` | Create a new product | 201 Created |

  -H "Content-Type: application/json" \| GET | `/api/products/{id}` | Get product by ID | 200 OK |

  -d '{| GET | `/api/products` | Get all products (paginated) | 200 OK |

    "name": "Updated Laptop",| PUT | `/api/products/{id}` | Update existing product | 200 OK |

    "description": "Updated description",| DELETE | `/api/products/{id}` | Delete product | 204 No Content |

    "price": 899.99

  }'## 📄 Pagination

```

The API supports pagination and sorting for the `GET /api/products` endpoint.

### Delete Product

### Query Parameters

```bash

curl -X DELETE http://localhost:8080/api/products/1| Parameter | Type | Default | Description |

```|-----------|------|---------|-------------|

| `page` | integer | 0 | Page number (0-indexed) |

## 📁 Project Structure| `size` | integer | 10 | Number of items per page |

| `sort` | string | id,asc | Sort field and direction |

```text

src/main/java/com/example/crudapi/### Sorting Examples

├── CrudApiApplication.java           # Main application

├── config/- Sort by name (ascending): `sort=name,asc`

│   ├── DataLoader.java               # Sample data loader- Sort by price (descending): `sort=price,desc`

│   └── OpenAPIConfig.java            # Swagger config- Multiple sorts: `sort=price,desc&sort=name,asc`

├── controller/

│   └── ProductController.java        # REST endpoints### Response Structure

├── dto/

│   └── ProductDTO.java               # Data transfer object```json

├── entity/{

│   └── Product.java                  # JPA entity  "content": [...],           // Array of products

├── exception/  "pageable": {...},          // Pagination metadata

│   ├── ErrorResponse.java            # Error response model  "totalPages": 3,            // Total number of pages

│   ├── GlobalExceptionHandler.java   # Global error handler  "totalElements": 25,        // Total number of items

│   └── ResourceNotFoundException.java # Custom exception  "size": 10,                 // Current page size

├── repository/  "number": 0,                // Current page number

│   └── ProductRepository.java        # JPA repository  "first": true,              // Is first page

└── service/  "last": false,              // Is last page

    ├── ProductService.java           # Service interface  "empty": false              // Is page empty

    └── ProductServiceImpl.java       # Service implementation}

``````



## 🧪 Testing with Swagger UI## 📝 Example Requests



1. Start the application### 1. Create a Product

2. Open <http://localhost:8080/swagger-ui.html>

3. Try out the API endpoints directly from the browser**Request:**

4. View request/response schemas and examples```bash

curl -X POST http://localhost:8080/api/products \

---  -H "Content-Type: application/json" \

  -d '{

**Built with Spring Boot 3.2.0** | **Java 17**    "name": "Wireless Earbuds",

    "description": "True wireless earbuds with active noise cancellation",
    "price": 79.99
  }'
```

**Response (201 Created):**
```json
{
  "id": 1,
  "name": "Wireless Earbuds",
  "description": "True wireless earbuds with active noise cancellation",
  "price": 79.99,
  "createdAt": "2025-10-29T17:12:52",
  "updatedAt": "2025-10-29T17:12:52"
}
```

### 2. Get Product by ID

**Request:**
```bash
curl http://localhost:8080/api/products/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Wireless Earbuds",
  "description": "True wireless earbuds with active noise cancellation",
  "price": 79.99,
  "createdAt": "2025-10-29T17:12:52",
  "updatedAt": "2025-10-29T17:12:52"
}
```

### 3. Get All Products (Paginated)

**Request:**
```bash
curl "http://localhost:8080/api/products?page=0&size=5&sort=price,desc"
```

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": 5,
      "name": "4K Monitor",
      "description": "27-inch 4K UHD monitor with HDR support",
      "price": 399.99,
      "createdAt": "2025-10-29T17:12:52",
      "updatedAt": "2025-10-29T17:12:52"
    }
    // ... more products
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 5,
    "sort": {
      "sorted": true,
      "unsorted": false,
      "empty": false
    }
  },
  "totalPages": 3,
  "totalElements": 15,
  "size": 5,
  "number": 0
}
```

### 4. Update a Product

**Request:**
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Wireless Earbuds Pro",
    "description": "Premium wireless earbuds with advanced ANC",
    "price": 99.99
  }'
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Wireless Earbuds Pro",
  "description": "Premium wireless earbuds with advanced ANC",
  "price": 99.99,
  "createdAt": "2025-10-29T17:12:52",
  "updatedAt": "2025-10-29T17:14:41"
}
```

### 5. Delete a Product

**Request:**
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

**Response (204 No Content):**
```
(Empty response body)
```

## 💾 Database

### Entity Schema

**Product Table:**

| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| description | VARCHAR(500) | |
| price | DOUBLE | NOT NULL |
| created_at | TIMESTAMP | AUTO-GENERATED |
| updated_at | TIMESTAMP | AUTO-UPDATED |

### Sample Data

The application comes with 15 pre-loaded sample products including laptops, accessories, and peripherals. See `data.sql` for details.

## ⚠️ Error Handling

The API uses consistent error responses across all endpoints.

### Error Response Format

```json
{
  "timestamp": "2025-10-29T17:12:52",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 999",
  "path": "/api/products/999"
}
```

### Validation Error Response

```json
{
  "timestamp": "2025-10-29T17:12:52",
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid input data",
  "path": "/api/products",
  "validationErrors": {
    "name": "Product name is required",
    "price": "Price must be positive"
  }
}
```

### HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Request successful |
| 201 Created | Resource created successfully |
| 204 No Content | Delete successful |
| 400 Bad Request | Invalid input data |
| 404 Not Found | Resource not found |
| 500 Internal Server Error | Server error |

## 🎯 Testing with Swagger UI

1. Navigate to http://localhost:8080/swagger-ui.html
2. Expand any endpoint (e.g., "POST /api/products")
3. Click "Try it out"
4. Fill in the request body
5. Click "Execute"
6. View the response below

## 🔧 Configuration

Key configuration in `application.yml`:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:h2:mem:productdb
    username: sa
    password: 

  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
```

## 📦 Building for Production

```bash
# Package as JAR
mvn clean package

# Run the JAR
java -jar target/spring-boot-crud-api-1.0.0.jar
```

## 🤝 Contributing

Feel free to submit issues and enhancement requests!

## 📄 License

MIT License - feel free to use this project for learning and development.

---

**Created by MiniMax Agent** | 2025
