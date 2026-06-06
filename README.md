# URL Shortener Service

A scalable URL Shortener backend built using Spring Boot, MySQL, Redis, and REST APIs.

The application generates shortened URLs, redirects users to original URLs, caches frequently accessed URLs using Redis, and protects APIs using rate limiting.

---

## Features

### URL Shortening
- Generate unique short URLs from long URLs.
- Store URL mappings in MySQL.

### URL Redirection
- Redirect users using HTTP 302 redirects.
- Lookup original URL using short code.

### Redis Caching
- Implemented Cache-Aside pattern.
- Reduces database lookups for frequently accessed URLs.

### Rate Limiting
- Restricts excessive API requests.
- Implemented using Redis.

### DTO-Based API Design
- Separate request and response models.
- Clean and maintainable architecture.

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Redis
- Maven
- Lombok

---

## Architecture

Controller
↓
Service
↓
Redis Cache
↓
MySQL Database

---

## API Endpoints

### Create Short URL

POST /shorten

Request

```json
{
  "longUrl": "https://leetcode.com"
}
```

Response

```json
{
  "shortUrl":"http://localhost:8080/abc123"
}
```

---

### Redirect URL

GET /{shortCode}

Example

GET /abc123

Response

HTTP 302 Redirect

---

## Database Schema

### url_mapping

| Column | Type |
|----------|----------|
| id | BIGINT |
| short_code | VARCHAR |
| long_url | VARCHAR |

---

## Redis Usage

### URL Cache

Key

abc123

Value

https://leetcode.com

### Rate Limiting

Key

user-ip

Value

request-count

---

## Future Enhancements

- Click Analytics
- Custom Alias Support
- URL Expiration
- JWT Authentication
- Swagger Documentation
- Docker Deployment
- Unit Testing
- Distributed Rate Limiting

---

## Author

Pal
