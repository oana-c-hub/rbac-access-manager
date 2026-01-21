# RBAC Access Manager

## Overview

RBAC Access Manager is a Spring Boot backend application that implements a basic Role-Based Access Control (RBAC) system.

The project manages users, roles, and permissions, where user access rights are derived from the permissions assigned to their role.

---

## Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Hibernate
* Swagger (OpenAPI)
* JUnit 5 & Mockito

---

## Core Model

* **Permission** – represents a single action
* **Role** – groups multiple permissions
* **User** – has exactly one role

Roles and permissions are linked through a many-to-many relationship.

---

## API

The application exposes REST endpoints for:

* managing permissions
* managing roles
* managing users

Swagger UI is available at:

```
http://localhost:8080/swagger-ui.html
```

---

## Testing

Unit tests are written with JUnit and Mockito and focus on the service layer.

Repositories are mocked to verify:

* business rules
* validations
* error scenarios

---

