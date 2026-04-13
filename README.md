# Food Ordering System - Backend

This is the backend server for the Food Ordering System, built with Spring Boot and MySQL.

## Tech Stack
- **Java 17+**
- **Spring Boot 4.x**
- **Spring Data JPA** (Hibernate)
- **Spring Security** (JWT Authentication)
- **MySQL Database**
- **Lombok**
- **Maven**

## Prerequisites
Before running the application, ensure you have the following installed:
- [JDK 17 or higher](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/download.cgi)
- [MySQL Server](https://dev.mysql.com/downloads/installer/)

## Setup Instructions

### 1. Database Configuration
1. Open your MySQL client (e.g., MySQL Workbench or Command Line).
2. Create a new database named `food_ordering_db`:
   ```sql
   CREATE DATABASE food_ordering_db;
   ```
3. Execute the [database.sql](./database.sql) file provided in the root directory to create the required tables and insert initial admin/customer credentials.

### 2. Configure Application Properties
Navigate to `src/main/resources/application.properties` and update the MySQL credentials with your local setup:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Run the Application
Open a terminal in the `food-ordering-system` directory and run:

```bash
mvn clean install
mvn spring-boot:run
```
The server will start on `http://localhost:8080`.

## Initial Credentials
After running the SQL script, you can use these accounts to log in:

- **Admin Account**:
  - Email: `admin@gmail.com`
  - Password: `admin1234`
- **Customer Account**:
  - Email: `customer1@gmail.com`
  - Password: `cust1234`

## API Base URL
The API is accessible at: `http://localhost:8080/api`
