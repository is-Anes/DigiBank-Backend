# DigiBank - User Service

User microservice for the DigiBank application. This service handles user management, authentication, accounts, cards, transactions, and related operations.

## Technology Stack

- **Java 11**
- **Spring Boot 2.4.2**
- **Spring Security OAuth2**
- **MongoDB**
- **Maven**

## Features

- User management and authentication
- Account management
- Card management
- Transaction processing
- Bank and branch information
- KYC (Know Your Customer) photo uploads
- File storage service
- Swagger API documentation

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- MongoDB instance

## Configuration

Update `src/main/resources/application.properties` with your MongoDB connection details:

```properties
spring.data.mongodb.uri=mongodb://your-host:port/your-database
server.port=8080
```

## Building and Running

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

## API Documentation

Once the application is running, access Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/User/
│   │   ├── Configuration/     # Bean and Swagger configuration
│   │   ├── Controller/         # REST controllers
│   │   ├── DAO/                # Data Access Objects
│   │   ├── Model/              # Entity models
│   │   ├── Repository/         # MongoDB repositories
│   │   ├── security/           # Security configuration
│   │   └── Service/            # Business logic services
│   └── resources/
│       └── application.properties
```

## License

This project is part of the DigiBank application.

