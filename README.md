# 🔗 URL Shortener API

A RESTful URL Shortener API built with **Spring Boot**, **Spring Data JPA**, and **MySQL**. The application allows users to create shortened URLs, retrieve original URLs, update and delete existing short URLs, and track URL access statistics.

This project was built as a backend portfolio project to demonstrate REST API development, layered architecture, validation, exception handling, database integration, and API documentation.

---

## 🚀 Features

* Create a shortened URL
* Retrieve the original URL
* Update an existing shortened URL
* Delete a shortened URL
* Track URL access statistics
* Automatic short code generation
* Request validation
* Global exception handling
* Swagger/OpenAPI documentation
* Optional redirect endpoint

---

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring MVC
* Spring Data JPA (Hibernate)
* MySQL
* Maven
* Lombok
* Bean Validation (Jakarta Validation)
* Swagger / OpenAPI (SpringDoc)

---

## 📁 Project Structure

```
src
└── main
    ├── java
    │   └── com.raphael.urlshortener
    │       ├── controller
    │       ├── dto
    │       │   ├── request
    │       │   └── response
    │       ├── entity
    │       ├── exception
    │       ├── repository
    │       ├── service
    │       │   └── impl
    │       ├── util
    │       └── config
    └── resources
        └── application.properties
```

---

## ⚙️ Getting Started

### Clone the repository

```bash
git clone https://github.com/Oche1-deals/URL-Shortening-API.git

cd url-shortener
```

---

### Configure MySQL

Create a database:

```sql
CREATE DATABASE url_shortener_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

### Run the application

```bash
mvn spring-boot:run
```

or run the project directly from your IDE.

The API will start on:

```
http://localhost:8080
```

---

# 📖 API Endpoints

## Create Short URL

**POST**

```
/shorten
```

Request

```json
{
  "url": "https://www.google.com"
}
```

Response

```json
{
  "id": 1,
  "url": "https://www.google.com",
  "shortCode": "AbC123",
  "createdAt": "...",
  "updatedAt": "..."
}
```

---

## Retrieve Original URL

**GET**

```
/shorten/{shortCode}
```

Example

```
GET /shorten/AbC123
```

---

## Update URL

**PUT**

```
/shorten/{shortCode}
```

Request

```json
{
  "url": "https://www.youtube.com"
}
```

---

## Delete URL

**DELETE**

```
/shorten/{shortCode}
```

Returns

```
204 No Content
```

---

## URL Statistics

**GET**

```
/shorten/{shortCode}/stats
```

Response

```json
{
  "id": 1,
  "url": "https://www.google.com",
  "shortCode": "AbC123",
  "accessCount": 15,
  "createdAt": "...",
  "updatedAt": "..."
}
```

---

## Redirect Endpoint (Optional)

```
GET /shorten/{shortCode}/redirect
```

Returns

```
302 Found
```

and redirects the client to the original URL.

---

# 📑 Swagger Documentation

Once the application is running, open:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

---

# 🧪 Testing

The API was tested using Postman.

Test cases include:

* Successful URL creation
* URL retrieval
* URL update
* URL deletion
* Statistics retrieval
* Redirect functionality
* Invalid request validation
* Non-existent short code handling

---

# 📌 Future Improvements

* User authentication with JWT
* URL expiration
* Custom short codes
* QR code generation
* Click analytics by IP and device
* Rate limiting
* Redis caching
* Docker support
* Unit and integration tests
* Deployment to Render or Railway

---

# 👨‍💻 Author

**Raphael Odoh**

Backend Java Developer

If you found this project useful, feel free to star the repository.

PROJECT LINK:https://roadmap.sh/projects/url-shortening-service
