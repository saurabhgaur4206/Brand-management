# Brand Management System (Spring Boot + PostgreSQL)

## 🧾 Overview
The **Brand Management System** is a RESTful API built using **Spring Boot**, **Spring Data JPA**, and **PostgreSQL**.  
It allows users to manage brands, upload brand images, approve or reject brands, and add customer reviews.  

---

## ⚙️ Tech Stack
- Java 17+
- Spring Boot 3.x
- Spring Data JPA (Hibernate)
- PostgreSQL
- Lombok
- Spring Validation
- Postman (for API testing)

---

## 🗂 Folder Structure
```
brand-management/
│
├── pom.xml
├── README.md
├── uploads/
│
└── src/
    ├── main/java/management/brandmanagement/
    │   ├── BrandManagementApplication.java
    │   ├── controller/
    │   ├── entity/
    │   ├── repository/
    │   ├── service/
    │   ├── dto/
    │   ├── config/
    │   └── exception/
    │
    └── resources/
        ├── application.properties
        ├── static/
        └── templates/
```

---

## 🧰 Setup Instructions

### 1️⃣ Prerequisites
- Java 17 or higher
- PostgreSQL installed and running
- Maven installed

### 2️⃣ Create Database
```sql
CREATE DATABASE branddbb;
CREATE USER branduser WITH ENCRYPTED PASSWORD 'password';
GRANT ALL PRIVILEGES ON DATABASE branddb TO userr;
```

### 3️⃣ Configure `application.properties`
```
spring.datasource.url=jdbc:postgresql://localhost:5432/branddb
spring.datasource.username=yourname
spring.datasource.password=yourpass
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
app.file.upload-dir=uploads
server.port=8080
```

### 4️⃣ Run the Application
```bash
mvn spring-boot:run
```
or run the main class from your IDE:
`BrandManagementApplication.java`

---

## 🌐 API Endpoints

### Brand APIs
| Method | Endpoint | Description |
|---------|-----------|-------------|
| POST | `/api/brands` | Create a new brand |
| GET | `/api/brands` | Get all brands |
| GET | `/api/brands/{id}` | Get brand by ID |
| PUT | `/api/brands/{id}` | Update brand |
| DELETE | `/api/brands/{id}` | Delete brand |
| POST | `/api/brands/{id}/approve` | Approve or reject brand |

### Image Upload APIs
| Method | Endpoint | Description |
|---------|-----------|-------------|
| POST | `/api/brands/{id}/images` | Upload an image for a brand |

### Review APIs
| Method | Endpoint | Description |
|---------|-----------|-------------|
| POST | `/api/brands/{id}/reviews` | Add a review for a brand |


---

## 🧪 Testing Using Postman

### 1️⃣ Create a Brand
**POST** → `http://localhost:8080/api/brands`
```json
{
   "id":"1",
  "name": "Nike",
  "description": "Sports brand",
  "website": "https://nike.com"
}
```

---

### 2️⃣ Upload Image
**POST** → `http://localhost:8080/api/brands/1/images`  
Body → form-data  
| Key | Type | Value |
|------|------|--------|
| file | File | select image file |

---

### 3️⃣ Approve Brand
**POST** → `http://localhost:8080/api/brands/1/approve?approved=true`

---

### 4️⃣ Add Review
**POST** → `http://localhost:8080/api/brands/1/reviews`
```json
{
  "author": "Saurabh",
  "rating": 5,
  "message": "Excellent brand!"
}
```

---

### 5️⃣ Fetch Brand Details
**GET** → `http://localhost:8080/api/brands/1`

**Example Response:**
```json
{
  "id": 1,
  "name": "Nike",
  "description": "Sports brand",
  "approved": true,
  "averageRating": 5.0,
  "images": [
    {
      "id": 2,
      "filename": "nike_logo.png",
      "url": "/uploads/nike_logo.png"
    }
  ],
  "reviews": [
    {
      "id": 3,
      "author": "Saurabh",
      "rating": 5,
      "message": "Excellent brand!"
    }
  ]
}
```

---






## 🧾 Example Database Tables

**brands**
| id | name | description | approved | average_rating |
|----|------|--------------|-----------|----------------|

**brand_images**
| id | filename | url | brand_id |

**reviews**
| id | brand_id | author | rating | message |

---

## 🧰 Run & Build Commands
| Command | Purpose |
|----------|----------|
| `mvn spring-boot:run` | Run the application |
| `mvn clean install` | Build project |
| `mvn test` | Run tests |

---

## 📘 Author
**Developed by:** Saurabh Gaur  
**Purpose:** Academic Mini Project — Brand Management API (Spring Boot + PostgreSQL)

---
