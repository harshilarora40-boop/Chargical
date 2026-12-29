# Chargical – EV Charging Station Booking System

Chargical is an **in-development EV charging station booking platform**. The goal is to let customers find charging stations, reserve a charging time slot, make a payment, and view the resulting charging session. The longer-term plan also includes station-owner workflows and marketplace-style payment settlement.

> **Project status:** Under development  
> **Last updated:** 29 December 2026  
> **Current approach:** Build a modular monolithic Spring Boot application first; consider microservices as a later phase.

## Project progress

**Estimated overall progress: 25/100**

This is a manual estimate of progress toward the planned MVP, not an automated measurement of lines of code. The foundational backend work is underway, but the application does not yet have completed REST APIs, authentication, a frontend, payment integration, or end-to-end tests.

| Area | Current status |
|---|---|
| Project planning and initial architecture | Completed |
| Spring Boot project setup (Java 21, Maven) | Completed |
| MySQL connection and database setup | Completed |
| Core entity classes and initial table generation | Completed; schema details still need a final constraint/nullability check |
| Repository interfaces for the five entities | Completed |
| Custom exception and global exception-handling structure | Created; currently covers resource-not-found handling |
| User service implementation | In progress; business validations are pending |
| DTOs and request validation | Not started |
| REST controllers and API endpoints | Not started |
| Authentication and role-based authorization | Not started |
| React frontend | Not started |
| Payment gateway and owner settlement | Planned |
| Integration testing and deployment | Not started |

## Tech stack

### Backend

- Java 21
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Lombok

### Frontend – planned

- React
- Vite
- Tailwind CSS
- React Router
- Axios

The frontend has not been implemented yet. The current development work is focused on the backend foundation.

## Architecture

The first version is being developed as a **modular monolith**. The intended request flow is:

```text
React Frontend (planned)
        |
        v
REST Controllers (planned)
        |
        v
Service Layer (in progress)
        |
        v
Repository Layer (interfaces created)
        |
        v
MySQL Database
```

The codebase is organized into packages for configuration, controllers, DTOs, entities, exceptions, repositories, and services. The service implementation classes are kept under `service.impl`.

## Database design

The initial database design contains five core tables.

| Table | Purpose | Main fields |
|---|---|---|
| `users` | Stores customer and administrator accounts | `user_id`, `name`, `email`, `password`, `role` |
| `stations` | Stores EV charging station information | `station_id`, `station_name`, `location`, `charger_type`, `price_per_unit`, `station_status` |
| `bookings` | Stores customer reservations | `booking_id`, `user_id`, `station_id`, `slot_date`, `start_time`, `end_time`, `booking_status` |
| `payments` | Stores payment information for a booking | `payment_id`, `booking_id`, `amount`, `payment_status`, `transaction_id` |
| `charging_sessions` | Stores actual charging-session details | `session_id`, `booking_id`, `start_time`, `end_time`, `units_consumed`, `total_amount` |

### Relationships

- One user can have many bookings.
- One station can have many bookings.
- One booking can have zero or one payment record.
- One booking can have zero or one charging-session record.

The `users.role` field uses the `Role` enum (`ADMIN`, `USER`). Normal public registration is intended to assign `USER` on the backend. Administrator accounts will be provisioned through a controlled process; the public registration form will not allow a user to choose the `ADMIN` role.

The entity classes have been created and Hibernate has generated the initial tables in the `chargical` database. Foreign-key, unique-key, and nullability details still need a final verification against the actual MySQL schema.

## Work completed so far

- Created the Spring Boot Maven project using Java 21.
- Added the initial backend dependencies: Spring Web, Spring Data JPA, MySQL Driver, Lombok, and Spring Boot DevTools.
- Created the `chargical` MySQL database and configured the application datasource.
- Created the five core JPA entity classes: `Users`, `Stations`, `Bookings`, `Payments`, and `ChargingSessions`.
- Created the supporting enums for user roles, charger type, station status, booking status, and payment status.
- Generated the initial database tables from the JPA entities.
- Created repository interfaces for all five entities using `JpaRepository`:
  - `UsersRepository`
  - `StationsRepository`
  - `BookingsRepository`
  - `PaymentsRepository`
  - `ChargingSessionsRepository`
- Added the initial exception-handling classes:
  - `ResourceNotFoundException`
  - `ErrorResponse`
  - `GlobalExceptionHandler`
- Started the user service interface and implementation. Basic save/fetch operations are being developed.
- Enabled Lombok annotation processing in IntelliJ IDEA and confirmed that the project build completes without compilation errors at the current stage.

## Development roadmap

### Backend foundation

- [x] Create Spring Boot project and package structure
- [x] Configure MySQL connection
- [x] Create the five core entities and initial tables
- [x] Create repository interfaces
- [x] Create initial custom exception-handling structure
- [ ] Finish service-layer methods and business validations
- [ ] Add DTOs and request validation
- [ ] Build REST controllers and CRUD APIs
- [ ] Add authentication, password hashing, JWT, and role-based access control

### Application features

- [ ] Station listing and station search
- [ ] Booking creation and slot-availability checks
- [ ] Booking status management
- [ ] Payment gateway integration and payment verification
- [ ] Charging-session tracking and billing
- [ ] Station-owner workflows and marketplace settlement, subject to payment-provider eligibility and onboarding requirements
- [ ] React frontend integration
- [ ] End-to-end testing and deployment

### Future architecture improvement

- [ ] Evaluate and refactor suitable modules into microservices after the monolithic MVP is stable.

## Running the backend

Prerequisites:

- JDK 21
- Maven (or use the Maven wrapper if included in the project)
- MySQL Server

1. Create a MySQL database named `chargical`, or configure the application to create it during startup.
2. Set your own database username and password in `src/main/resources/application.properties`. **Do not commit passwords, API keys, JWT secrets, or other credentials to GitHub.**
3. Open the project in IntelliJ IDEA or another Java IDE.
4. Run the `ChargicalApplication` main class, or run the project with Maven:

   ```bash
   mvn spring-boot:run
   ```

Example datasource configuration (replace the username and password with your local values):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/chargical?createDatabaseIfNotExist=true
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

These settings are for local development. Review schema-management and secret-management settings before deploying the application.

## Current limitations

- The project is not production-ready yet.
- REST endpoints and the React frontend are not implemented yet.
- Authentication and authorization are not implemented yet.
- Password hashing must be added before real user registration is used.
- Payment gateway integration and actual owner settlements are still planned.
- Database constraints and relationships should be verified against the generated MySQL schema.
- Automated tests and deployment configuration are still pending.

## Notes

Chargical is being developed incrementally as a learning and project-development exercise. Features listed as planned or pending should not be treated as implemented functionality. The progress score will be revised as development milestones are completed.
