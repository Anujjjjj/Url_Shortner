# URL Shortener

A simple Spring Boot URL shortening service built with Java 17 and Spring Data JPA.

## Overview

This project provides a minimal URL shortener API that:
- Stores long URLs in a MySQL database
- Generates a short code using Base62 encoding
- Redirects short codes back to the original URL

## Technology Stack

- Java 17
- Spring Boot 3.5.x
- Spring Web
- Spring Data JPA
- MySQL Connector/J
- Lombok

## Features

- `GET /shorten?url=<longUrl>`: Create or retrieve a short URL code for a long URL
- `GET /{shortCode}`: Redirect to the original long URL
- `GET /test`: Test endpoint that creates a short URL for `https://google.com`

## Configuration

The application uses `src/main/resources/application.properties` for database settings.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:8080/url_shortener
spring.datasource.username=root
spring.datasource.password=Anuj@123
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Update the datasource URL, username, and password to match your MySQL setup.

## Build and Run

Use Maven to build and run the application.

```bash
mvn clean package
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/urlshortener-0.0.1-SNAPSHOT.jar
```

## API Usage

### Shorten a URL

```http
GET /shorten?url=https://example.com
```

Response example:

```text
abc123
```

### Redirect a short code

```http
GET /abc123
```

This will redirect the browser to the original long URL.

### Test endpoint

```http
GET /test
```

## Notes

- MySQL is required to run the application.
- The current database port is configured as `8080` in `application.properties`; typically MySQL uses `3306`, so verify your local settings.
- The service uses JPA to automatically create/update the schema.

## Project Structure

- `src/main/java/com/anuj/urlshortener/controller` - REST controllers
- `src/main/java/com/anuj/urlshortener/service` - business logic
- `src/main/java/com/anuj/urlshortener/repository` - JPA repository interfaces
- `src/main/java/com/anuj/urlshortener/entity` - database entities
- `src/main/java/com/anuj/urlshortener/util` - URL encoding utilities

## License

This project is provided as-is.
