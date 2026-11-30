
# BankX – Banking and Financial Management System

BankX is a Java-based banking and financial management system developed as an educational project. It demonstrates core Object-Oriented Programming concepts, banking operations, transaction management, exception handling, multithreading, and generic programming.

The project is being developed with a web-based frontend and a Java backend using Spring Boot.

## Project Overview

BankX provides a simple and user-friendly interface for managing bank accounts and performing basic banking operations.

The system includes account management, deposits, withdrawals, fund transfers, and transaction history.

## Features

### Banking Operations

- Create savings and current accounts
- Generate unique account numbers
- Deposit money into accounts
- Withdraw money from accounts
- Transfer money between accounts
- View account details
- View transaction history
- Apply minimum balance rules for savings accounts
- Support overdraft limits for current accounts

### Java Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Packages
- Exception Handling
- Custom Exceptions
- Multithreading
- Enumerations
- Generics
- Wrapper Classes
- Autoboxing and Unboxing

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 27 | Backend programming |
| Spring Boot 4.2.0 | Backend application framework |
| Spring MVC | REST API development |
| Maven | Dependency management and build |
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| JavaScript | Frontend functionality |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
BankX/
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
│
├── src/
│   ├── com/
│   │   └── bankx/
│   │       ├── app/
│   │       ├── model/
│   │       ├── service/
│   │       ├── exception/
│   │       ├── interfaces/
│   │       ├── threads/
│   │       └── util/
│   │
│   └── main/
│       └── resources/
│           └── static/
│               ├── index.html
│               ├── style.css
│               └── script.js
│
├── pom.xml
├── BankX.iml
└── README.md
```

## Getting Started

### Prerequisites

Make sure the following are installed:

- Java Development Kit (JDK 27)
- IntelliJ IDEA
- Maven
- Git

### Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

Navigate to the project directory:

```bash
cd BankX
```

### Configure the Project

1. Open the project in IntelliJ IDEA.
2. Open `pom.xml`.
3. Allow IntelliJ to load the Maven project.
4. Make sure the project SDK is configured correctly.
5. Wait for Maven to download the dependencies.

### Run the Application

Run the following Java class from IntelliJ IDEA:

```text
com.bankx.app.BankXWebApplication
```

Alternatively, run the application using Maven:

```bash
mvn spring-boot:run
```

Once the application starts, open your browser and visit:

```text
http://localhost:8080
```

If port 8080 is already in use, configure another port in:

`src/main/resources/application.properties`

```properties
server.port=8081
```

Then access the application at:

```text
http://localhost:8081
```

## Current Development Status

BankX is under active development.

The frontend dashboard has been created using HTML, CSS, and JavaScript. The Spring Boot application has been configured to serve the frontend.

The next development steps include:

- Creating REST API endpoints
- Connecting frontend forms to the Java backend
- Integrating account management with the existing `BankService`
- Implementing backend transaction operations
- Connecting transaction history to the frontend
- Improving validation and error handling

## Data Storage

The project currently uses in-memory Java objects and browser local storage for demonstration purposes.

A database has not yet been integrated.

Data stored in memory may be lost when the backend application restarts. Browser local storage is used only for frontend demonstration data.

## Future Enhancements

- Database integration using MySQL or PostgreSQL
- User authentication and authorization
- Customer login and registration
- Secure password storage
- Persistent transaction records
- REST API integration for all banking operations
- Improved account and transaction dashboards
- Export transaction statements
- Automated testing

## Disclaimer

BankX is an educational project developed to demonstrate Java programming, object-oriented concepts, and full-stack application development.

This project is not intended for real banking operations or handling actual financial transactions.

## Author

Developed as a Java and full-stack development project.
