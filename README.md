# Appointment Booking System

A web-based appointment booking system for students and lecturers to schedule and manage appointments.

## Features

### Admin Module
- Add, Update, Delete Teachers
- Approve Student Registrations
- Schedule and Approve/Cancel Appointments
- View All Appointments and Messages
- Login/Logout

### Student Module
- Register and Login
- Search Teachers
- Book Appointments
- Send Messages to Teachers

## Technology Stack

- **Backend**: Spring Boot (Java)
- **Database**: MySQL
- **Frontend**: Thymeleaf Templates
- **Security**: Spring Security (BCrypt for passwords)
- **Logging**: SLF4J with Logback

## Prerequisites

- Java 17 or higher
- MySQL Server
- Maven

## Setup Instructions

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd Booking-Appointment
   ```

2. **Database Setup**
   - Install MySQL
   - Create a database named `appointment_db`
   - Update `src/main/resources/application.properties` with your MySQL credentials

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the Application**
   - Open browser to `http://localhost:8080`
   - Student login: `/student/login`
   - Admin dashboard: `/admin/dashboard` (after login)

## Project Structure

- `src/main/java/Booking/Appointment/`: Java source code
  - `controller/`: Web controllers (AdminController, StudentController)
  - `model/`: JPA entities (User, Teacher, Student, Appointment, Message)
  - `repository/`: JPA repositories
  - `service/`: Business logic services (UserService, AppointmentService, MessageService)
- `src/main/resources/templates/`: Thymeleaf templates
- `src/main/resources/application.properties`: Configuration
- `pom.xml`: Maven dependencies

## Database Schema

The SQL schema is defined in `src/main/resources/templates/sql/ss`.

Tables:
- users
- teachers
- students
- appointments
- messages

## Testing

Run tests with:
```bash
mvn test
```

### Test Cases

1. **User Registration**
   - Test successful registration
   - Test registration with existing username/email

2. **User Authentication**
   - Test successful login
   - Test failed login with wrong credentials

3. **Appointment Booking**
   - Test booking appointment
   - Test retrieving appointments by student/teacher

4. **Appointment Management**
   - Test approving appointment
   - Test cancelling appointment

5. **Message Sending**
   - Test sending message
   - Test retrieving messages for user

## Workflow and Execution

1. **Setup Environment**:
   - Install Java 17, MySQL, Maven
   - Create MySQL database `appointment_db`
   - Run SQL script from `src/main/resources/templates/sql/ss`

2. **Build Project**:
   ```bash
   mvn clean install
   ```

3. **Run Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access Application**:
   - Admin: http://localhost:8080/admin/dashboard
   - Student: http://localhost:8080/student/login

5. **Usage**:
   - Register as student or login as admin
   - Book appointments, send messages
   - Admin approves registrations and appointments

## System Architecture

### High-Level Architecture

- **Frontend**: Thymeleaf templates for server-side rendering
- **Backend**: Spring Boot MVC with REST endpoints
- **Database**: MySQL with JPA/Hibernate (Note: Requirement specifies Firebase, but MySQL used for relational data)
- **Security**: Spring Security with BCrypt password encoding
- **Logging**: SLF4J with Logback

### Architecture Diagram

```
[Browser] <-> [Spring Boot Controller] <-> [Service Layer] <-> [Repository Layer] <-> [MySQL Database]
              |
              v
         [Thymeleaf Templates]
```

### Layers

1. **Presentation Layer**: Controllers handle HTTP requests, render views
2. **Business Layer**: Services contain business logic
3. **Data Layer**: Repositories handle data persistence
4. **Database Layer**: MySQL for data storage

### Optimization

- **Code Level**: Modular structure, dependency injection, clean code principles
- **Architecture Level**: Layered architecture for separation of concerns
- **Database**: Indexed columns for query performance
- **Security**: Password hashing, role-based access

## GitHub Repository

[Link to public GitHub repository - ensure it's public]

## License

[Add license if applicable]