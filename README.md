A complete RESTful API for managing books with comprehensive testing examples using JUnit, Mockito, and Spring Boot Test.

📋 Table of Contents
Features

Tech Stack

Project Structure

Prerequisites

Installation & Setup

Running the Application

API Documentation

Testing

Docker Deployment

GitLab CI/CD

Contributing

License

✨ Features
RESTful API - CRUD operations for Book management

Database Integration - MySQL with Spring Data JPA

Comprehensive Testing - Unit, Integration, and Repository tests

Validation - Bean validation with custom error messages

Docker Support - Containerized application with MySQL

CI/CD Ready - GitLab CI pipeline configuration

Postman Collection - Ready-to-use API testing suite

Swagger/OpenAPI - API documentation (optional)

🛠 Tech Stack
Backend
Java 17 - Programming language

Spring Boot 3.1.5 - Framework

Spring Data JPA - Database access

Spring Web - REST API

Database
MySQL 8.0 - Relational database

Hibernate - ORM framework

Testing
JUnit 5 - Unit testing framework

Mockito - Mocking framework

Spring Boot Test - Integration testing

Testcontainers - Database testing (optional)

Tools
Maven - Build tool

Docker & Docker Compose - Containerization

GitLab CI/CD - Continuous Integration

Postman - API testing

📁 Project Structure
text
book-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/bookmanagement/
│   │   │   ├── BookManagementApplication.java    # Main class
│   │   │   ├── controller/
│   │   │   │   └── BookController.java          # REST Controller
│   │   │   ├── entity/
│   │   │   │   └── Book.java                    # JPA Entity
│   │   │   ├── repository/
│   │   │   │   └── BookRepository.java          # Spring Data Repository
│   │   │   ├── service/
│   │   │   │   └── BookService.java             # Business Logic
│   │   │   └── dto/                             # Data Transfer Objects
│   │   └── resources/
│   │       ├── application.properties           # Configuration
│   │       └── application-docker.properties    # Docker config
│   └── test/
│       ├── java/com/example/bookmanagement/
│       │   ├── controller/
│       │   │   └── BookControllerTest.java      # Controller tests
│       │   ├── service/
│       │   │   └── BookServiceTest.java         # Service unit tests
│       │   └── repository/
│       │       └── BookRepositoryTest.java      # Repository tests
│       └── resources/
│           └── application-test.properties      # Test configuration
├── docker/
│   ├── Dockerfile                              # Spring Boot Dockerfile
│   └── docker-compose.yml                      # Multi-container setup
├── scripts/
│   ├── init.sql                               # Database initialization
│   └── run-docker.sh                          # Docker startup script
├── .gitlab-ci.yml                             # CI/CD pipeline
├── pom.xml                                    # Maven dependencies
└── README.md                                  # This file
📋 Prerequisites
Before you begin, ensure you have installed:

Java 17 or higher

Maven 3.6+

MySQL 8.0 (or Docker)

Docker and Docker Compose (optional)

Git

🚀 Installation & Setup
1. Clone the Repository
bash
git clone https://gitlab.com/your-username/book-management.git
cd book-management
2. Configure Database
Option A: Using Local MySQL
bash
# Create database
mysql -u root -p
CREATE DATABASE book_db;
CREATE USER 'bookuser'@'localhost' IDENTIFIED BY 'bookpassword';
GRANT ALL PRIVILEGES ON book_db.* TO 'bookuser'@'localhost';
FLUSH PRIVILEGES;
EXIT;
Option B: Using Docker MySQL
bash
# Start only MySQL
docker-compose up mysql -d
3. Update Configuration
Edit src/main/resources/application.properties:

properties
spring.datasource.url=jdbc:mysql://localhost:3306/book_db
spring.datasource.username=bookuser
spring.datasource.password=bookpassword
🏃 Running the Application
Method 1: Local Development
bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# The application will start at: http://localhost:8080
Method 2: Using Docker (Recommended)
bash
# Build and run all services (MySQL + Spring Boot)
docker-compose up --build

# Or run in detached mode
docker-compose up -d --build

# Check running containers
docker-compose ps

# View logs
docker-compose logs -f app
Method 3: Run JAR File
bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/book-management-1.0.0.jar

# With custom profile
java -jar target/book-management-1.0.0.jar \
  --spring.profiles.active=prod
📚 API Documentation
Base URL
text
http://localhost:8080/api
Endpoints
Method	Endpoint	Description	Status Codes
GET	/books	Get all books	200 OK
GET	/books/{id}	Get book by ID	200 OK, 404 Not Found
POST	/books	Create new book	201 Created, 400 Bad Request
PUT	/books/{id}	Update existing book	200 OK, 404 Not Found
DELETE	/books/{id}	Delete book	204 No Content
GET	/books/author/{author}	Get books by author	200 OK
GET	/books/year/{year}	Get books by publication year	200 OK
Sample Requests
Create a Book
bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert Martin",
    "publicationYear": 2008,
    "price": 45.99
  }'
Get All Books
bash
curl -X GET http://localhost:8080/api/books
Get Book by ID
bash
curl -X GET http://localhost:8080/api/books/1
Update Book
bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code - Revised",
    "author": "Robert C. Martin",
    "publicationYear": 2020,
    "price": 49.99
  }'
Delete Book
bash
curl -X DELETE http://localhost:8080/api/books/1
🧪 Testing
Run All Tests
bash
mvn test

# With coverage report
mvn test jacoco:report
Run Specific Test Types
bash
# Unit tests only
mvn test -Dtest="*ServiceTest"

# Integration tests
mvn test -Dtest="*ControllerTest"

# Repository tests
mvn test -Dtest="*RepositoryTest"

# Single test class
mvn test -Dtest=BookServiceTest

# Single test method
mvn test -Dtest=BookServiceTest#saveBook_Success
Test Reports
After running tests, check:

Unit Test Report: target/surefire-reports/

Coverage Report: target/site/jacoco/ (open index.html)

Test Structure
1. Service Layer Tests (BookServiceTest)
Unit tests for business logic

Mocked dependencies using Mockito

Tests all CRUD operations

2. Controller Layer Tests (BookControllerTest)
Integration tests for REST endpoints

Uses @WebMvcTest and MockMvc

Tests HTTP status codes and responses

3. Repository Layer Tests (BookRepositoryTest)
Database integration tests

Uses @DataJpaTest with in-memory H2 database

Tests JPA queries and mappings

🐳 Docker Deployment
Docker Commands
bash
# Build Docker image
docker build -t book-management-app .

# Run container
docker run -p 8080:8080 \
  -e "SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/book_db" \
  -e "SPRING_DATASOURCE_USERNAME=bookuser" \
  -e "SPRING_DATASOURCE_PASSWORD=bookpassword" \
  book-management-app

# Using Docker Compose
docker-compose up --build

# Stop and remove
docker-compose down

# Clean up
docker system prune -a
Docker Compose Services
yaml
services:
  mysql:
    image: mysql:8.0
    environment:
      - MYSQL_DATABASE=book_db
      - MYSQL_ROOT_PASSWORD=rootpassword
    ports:
      - "3306:3306"
    volumes:
      - mysql-data:/var/lib/mysql

  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/book_db
    depends_on:
      - mysql
🔄 GitLab CI/CD
The project includes a .gitlab-ci.yml file with the following pipeline stages:

Pipeline Stages
Build - Compile and package the application

Test - Run unit and integration tests

SonarQube Analysis - Code quality check (optional)

Docker Build - Build Docker image

Deploy - Deploy to environment

Environment Variables in GitLab
Configure these in GitLab CI/CD settings:

Variable	Description	Example
DOCKER_REGISTRY_URL	Docker registry URL	registry.gitlab.com
DOCKER_REGISTRY_USER	Docker registry username	your-username
DOCKER_REGISTRY_PASSWORD	Docker registry password/token	glpat-xxxxxx
SONAR_TOKEN	SonarQube token (optional)	squ_xxxxxx
Manual Pipeline Triggers
bash
# Trigger pipeline from command line
curl -X POST \
  -F "token=YOUR_GITLAB_TOKEN" \
  -F "ref=main" \
  "https://gitlab.com/api/v4/projects/:project_id/trigger/pipeline"
📊 Code Quality
Checkstyle
bash
# Run code style check
mvn checkstyle:check

# Generate checkstyle report
mvn checkstyle:checkstyle
PMD (Static Code Analysis)
bash
# Run PMD analysis
mvn pmd:check

# Generate PMD report
mvn pmd:pmd
SpotBugs
bash
# Run SpotBugs analysis
mvn spotbugs:check

# Generate SpotBugs report
mvn spotbugs:spotbugs
🗄️ Database Schema
Books Table
sql
CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    publication_year INT,
    price DECIMAL(10,2),
    created_at DATE,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    INDEX idx_author (author),
    INDEX idx_publication_year (publication_year),
    INDEX idx_title (title)
);
Sample Data
sql
INSERT INTO books (title, author, publication_year, price) VALUES
('Clean Code', 'Robert Martin', 2008, 45.99),
('Effective Java', 'Joshua Bloch', 2018, 55.50),
('Spring in Action', 'Craig Walls', 2020, 49.99);
🔧 Configuration
Application Properties
Development (application.properties):

properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/book_db
spring.datasource.username=bookuser
spring.datasource.password=bookpassword

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Logging
logging.level.com.example=DEBUG
Production (application-prod.properties):

properties
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
logging.level.root=WARN
Test (application-test.properties):

properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop
📦 Dependencies
Key dependencies in pom.xml:

xml
<dependencies>
    <!-- Spring Boot Starters -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- Database -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Testing -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
    
    <!-- Validation -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
</dependencies>
🚨 Troubleshooting
Common Issues
1. MySQL Connection Failed
bash
# Check MySQL is running
systemctl status mysql

# Test connection
mysql -u bookuser -p book_db

# Update connection string in application.properties
2. Port 8080 Already in Use
bash
# Find process using port 8080
netstat -ano | findstr :8080  # Windows
lsof -i :8080                 # Mac/Linux

# Kill the process
taskkill /PID <PID> /F        # Windows
kill -9 <PID>                 # Mac/Linux

# Or change port in application.properties
server.port=8081
3. Docker Build Failures
bash
# Clean Docker cache
docker system prune -a

# Rebuild with no cache
docker-compose build --no-cache

# Check Docker logs
docker-compose logs
4. Maven Dependencies Issue
bash
# Clean local repository
mvn dependency:purge-local-repository

# Update dependencies
mvn clean install -U
Logs and Debugging
bash
# View application logs
tail -f logs/application.log

# Docker container logs
docker-compose logs -f app

# Spring Boot debug mode
java -jar app.jar --debug

# Remote debugging
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 -jar app.jar
🤝 Contributing
Fork the repository

Create a feature branch

bash
git checkout -b feature/amazing-feature
Commit your changes

bash
git commit -m 'Add amazing feature'
Push to the branch

bash
git push origin feature/amazing-feature
Open a Pull Request

Development Guidelines
Write unit tests for new functionality

Follow existing code style

Update documentation

Ensure all tests pass before submitting PR

📄 License
This project is licensed under the MIT License - see the LICENSE file for details.

🙏 Acknowledgments
Spring Boot Documentation

JUnit 5 User Guide

Mockito Documentation

Docker Documentation

GitLab CI/CD Documentation

📞 Support
For support, please:

Check the Troubleshooting section

Search existing Issues

Create a new issue with detailed description

Happy Coding! 🚀