# Train Seat Allocation System

A Java Spring Boot application designed to manage trains, coaches, bays, seats, and seat allocation through RESTful APIs.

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

## Current Features

- Train Entity Management
- Coach Entity Management
- Bay Entity Management
- Seat Entity Management
- Bidirectional JPA Relationships
- Save Train, Coach, Bay, and Seat data into MySQL
- REST APIs for Train, Coach, Bay, and Seat management
- Fetch Train details by ID
- Fetch Coaches using Train ID
- DTO-based API responses
- Hierarchical data navigation design:
  - Train → Coaches
  - Coach → Bays
  - Bay → Seats
- Basic CRUD functionality under development

## Planned Features

- Complete hierarchical GET APIs
- Seat Availability Management
- Seat Allocation
- Passenger Management
- Booking and Cancellation
- Input Validation and Exception Handling
- DTO-based Request and Response Handling
- Unit Testing with JUnit 5 and Mockito
- Integration Testing
- GitHub Actions CI/CD Pipeline
- Docker Containerization
- Application Deployment

## Database Structure

```text
Train
  └── Coach
        └── Bay
              └── Seat
```

## API Navigation Structure

```text
GET /api/train/{trainId}
       |
       └── GET /api/train/{trainId}/coaches
                    |
                    └── GET /api/coach/{coachId}/bays
                                 |
                                 └── GET /api/bay/{bayId}/seats
```

## Project Status

Currently under active development.

Core entity management and initial REST APIs have been implemented. Working on hierarchical data retrieval, DTO implementation, and further backend functionality.

## Developer

Mohammad Asim
