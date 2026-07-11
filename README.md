# Inventory Management System

A professional, animated, and colorful Inventory Management System built with Spring Boot, MySQL, and Thymeleaf.

## Features
- **User Authentication**: Secure Login and Registration system.
- **Product Management**: Add, Update, Delete, and View products.
- **Stock Tracking**: Real-time stock updates with transaction history.
- **Low Stock Alerts**: Visual indicators for products below threshold.
- **Search & Filter**: Fast search functionality for inventory items.
- **Sales & Purchase History**: Detailed transaction logs.
- **Professional UI**: Modern, colorful, and animated frontend.

## Tech Stack
- **Backend**: Java, Spring Boot 3.x, Spring Security, Spring Data JPA.
- **Database**: MySQL.
- **Frontend**: Thymeleaf, HTML5, CSS3 (with animations), JavaScript (jQuery).
- **Tools**: Maven.

## Setup Instructions
1. **Database**: Create a MySQL database named `inventory_db`.
2. **Configuration**: Update `src/main/resources/application.properties` with your MySQL username and password.
3. **Build**: Run `mvn clean install`.
4. **Run**: Run the application using `mvn spring-boot:run`.
5. **Access**: Open `http://localhost:8080` in your browser.

## Default Credentials
- After registration, you can use your own credentials.
- The system also supports a default `admin/admin` user if configured in security.
