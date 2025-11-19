# Account Service

A secure payroll management API built with **Spring Boot**, **Spring Security**, and **Domain-Driven Design (DDD)** principles.
This project simulates a corporate payroll system where employees can access their payroll records through authenticated and authorized API endpoints.

## Tech Stack
* **Java 17**
* **Spring Boot 3**
* **Spring Security 6**
* **Spring Data JPA / Hibernate**
* **PostgreSQL** (depending on profile)
* **REST API**
* **Domain-Driven Design (DDD) layered architecture**

## ✨ Features

* **User Authentication**

    * Username/password login
    * Secure password hashing
    * Stateless session (if JWT implemented)

* **Role-Based Access Control**

    * `ROLE_EMPLOYEE`
    * `ROLE_ADMIN`
    * Access rules enforced in controllers & security layer

* **Payroll Management**

    * View employee payroll data
    * Admin endpoints for payroll creation

* **Security Event Logging**

    * Tracks login, failed login attempts, unauthorized access

* **Centralized Exception Handling**

    * Converts domain exceptions → clean HTTP errors (e.g., `404 User not found`)

## Status
~~Completed as part of the **Hyperskill Java Backend Developer track**.~~

***Still in progress.*** 

This project demonstrates:

* Practical Spring Security knowledge
* Applying DDD concepts in a real backend app
* Designing multi-layer, maintainable enterprise architecture



