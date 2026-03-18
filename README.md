# 🛒 Product Management API

A Spring Boot REST API for managing products with features like **sorting, pagination, and combined pagination + sorting**.

---

## 🚀 Features

* 📦 Fetch all products
* 🔃 Sort products by any field
* 📄 Pagination support
* 🔀 Pagination with sorting
* 📊 Clean API response structure

---

## 🛠️ Tech Stack

* Java 8+
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL (or any RDBMS)
* Maven

---

## 📂 Project Structure

```
src/main/java/com/example/project
│
├── controller
│   └── ProductController.java
│
├── service
│   └── ProductService.java
│
├── repository
│   └── ProductRepository.java
│
├── entity
│   └── Product.java
│
└── dto
    └── APIResponse.java
```

---

## 📌 API Endpoints

### 1️⃣ Get All Products

```
GET /products
```

---

### 2️⃣ Get Products with Sorting

```
GET /products/{field}
```

✅ Example:

```
GET /products/price
```

---

### 3️⃣ Get Products with Pagination

```
GET /products/pagination/{pageNo}/{pageSize}
```

✅ Example:

```
GET /products/pagination/0/5
```

---

### 4️⃣ Get Products with Pagination + Sorting

```
GET /products/paginationAndSort/{pageNo}/{pageSize}/{field}
```

✅ Example:

```
GET /products/paginationAndSort/0/5/price
```

---

## 📊 Sample Response

```json
{
  "count": 5,
  "data": [
    {
      "id": 1,
      "name": "Laptop",
      "price": 50000
    }
  ]
}
```

---

## ⚙️ Configuration

Update your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
## 🧪 Testing

Use:

* Postman
* Swagger (if integrated)

---

## 👨‍💻 Author

**Durga Prasad**
📧 [durga9562@gmail.com](mailto:durga9562@gmail.com)

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!

---
