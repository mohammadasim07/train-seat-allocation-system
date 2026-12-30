# Train Seat Allocation System

A Java Spring Boot backend application designed to manage trains, coaches, bays, seats, and seat allocation through RESTful APIs.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Git & GitHub
- GitHub Actions (CI/CD - Planned)

## Implemented Features

- Train Entity Management
- Coach Entity Management
- Bay Entity Management
- Seat Entity Management
- Bidirectional JPA Relationships
- MySQL Database Integration
- REST APIs for Train, Coach, Bay, and Seat management
- Create and save Train, Coach, Bay, and Seat records
- Fetch Train details by ID
- Fetch Coaches using Train ID
- Fetch Bays using Coach ID
- Fetch Seats using Bay ID
- DTO-based API responses
- Hierarchical data navigation

## API Navigation Structure

```text
Train
  └── Coaches
        └── Bays
              └── Seats
```

## Planned Features

- Complete CRUD Operations
- Request and Response DTO Improvements
- Input Validation
- Global Exception Handling
- Unit Testing using JUnit 5 and Mockito
- Integration Testing
- Seat Availability Management
- Seat Allocation
- Passenger Management
- Booking and Cancellation
- GitHub Actions CI/CD Pipeline
- Docker Containerization
- Application Deployment

## Project Status

Currently under active development.

Core entity management, database relationships, and hierarchical GET APIs for Train, Coach, Bay, and Seat have been implemented.

## Developer

Mohammad Asim
