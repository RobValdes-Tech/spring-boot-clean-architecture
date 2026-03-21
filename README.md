# Spring Boot Clean Architecture

A complete implementation of **Uncle Bob's Clean Architecture** using Spring Boot, based on the [Baeldung article](https://www.baeldung.com/spring-boot-clean-architecture).

## Overview

This project demonstrates a **User Registration API** built with Clean Architecture principles, separating concerns into four distinct layers:

1. **Entity Layer** - Core business rules
2. **Use Case Layer** - Application-specific business rules (Interactors)
3. **Interface Adapters Layer** - Controllers, Gateways, Presenters
4. **Frameworks & Drivers Layer** - Spring Boot, H2 Database

## Architecture

```
src/main/java/com/baeldung/pattern/cleanarchitecture/
├── CleanArchitectureApplication.java       # Spring Boot main class + DI config
├── entity/
│   ├── User.java                           # Business entity interface
│   ├── UserFactory.java                    # Factory interface
│   ├── CommonUser.java                     # User implementation (password > 5 chars)
│   └── CommonUserFactory.java              # Factory implementation
├── usecase/
│   ├── UserInputBoundary.java              # Input boundary (use case interface)
│   ├── UserRegisterDsGateway.java          # DS Gateway output boundary
│   ├── UserPresenter.java                  # Presenter output boundary
│   ├── UserRequestModel.java               # Request DTO
│   ├── UserResponseModel.java              # Response DTO
│   ├── UserDsRequestModel.java             # DS Request DTO
│   └── UserRegisterInteractor.java         # Use case implementation
└── interfaceadapters/
    ├── controller/
    │   └── UserRegisterController.java     # REST Controller (@PostMapping /user)
    ├── dataaccess/
    │   ├── UserDataMapper.java             # JPA Entity mapper
    │   ├── JpaUserRepository.java          # Spring Data JPA repository
    │   └── JpaUser.java                   # UserRegisterDsGateway implementation
    └── presenter/
        └── UserResponseFormatter.java      # UserPresenter implementation
```

## Business Rules

- **Entity Rule**: User password must have more than 5 characters
- **Use Case Rule**: The system receives user name and password, validates the user doesn't exist, saves the new user with the creation time

## Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Data JPA | Included |
| H2 In-Memory DB | Included |
| JUnit 5 | Included |
| Mockito | Included |

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+

### Run the application
```bash
git clone https://github.com/bhanuunrivalled/spring-boot-clean-architecture.git
cd spring-boot-clean-architecture
mvn spring-boot:run
```

### Run tests
```bash
mvn test
```

## API Usage

### Register a user
```bash
curl -X POST http://localhost:8080/user \
  -H "Content-Type: application/json" \
  -d '{"login": "baeldung", "password": "baeldung123"}'
```

### Success Response
```json
{
  "login": "baeldung",
  "creationTime": "10:30:45"
}
```

### Error Responses
- `409 CONFLICT` - User already exists
- `409 CONFLICT` - User password must have more than 5 characters

## H2 Console

Access the in-memory database at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Key Clean Architecture Concepts

### Dependency Rule
Dependencies only point **inward**. Outer layers depend on inner layers, never the reverse.

### Dependency Inversion
The use case layer defines interfaces (`UserRegisterDsGateway`, `UserPresenter`). Outer layers implement them.

### The Interactor (Use Case)
`UserRegisterInteractor` orchestrates the business flow without knowing about HTTP or databases.

## Reference
- [Baeldung - Clean Architecture with Spring Boot](https://www.baeldung.com/spring-boot-clean-architecture)
- [Uncle Bob's Clean Architecture](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
