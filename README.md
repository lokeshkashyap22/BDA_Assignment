# Student Course Management System - BDA Assignment

## Overview
This is a comprehensive **Student Course Management System** built using **Spring Boot 3.2.0**, **JPA**, **JSP**, and **H2 Database**. The application demonstrates a many-to-many relationship between Students and Courses with full CRUD operations and a web-based user interface.

## 🎓 University Submission Details
- **Course**: Big Data Analytics (BDA)
- **Student**: Lokesh Kashyap
- **GitHub Repository**: https://github.com/lokeshkashyap22/BDA_Assignment.git

## 🚀 Features

### Core Functionality
- ✅ **Student Management**: Add, view, edit students
- ✅ **Course Management**: Add, view, edit courses  
- ✅ **Many-to-Many Relationship**: Students can enroll in multiple courses
- ✅ **Web Interface**: User-friendly JSP pages with responsive design
- ✅ **Data Validation**: Email validation, required field validation
- ✅ **Sample Data**: Auto-populated with 10 courses and 10 students for testing

### Technical Features
- ✅ **Spring Boot 3.2.0** - Modern Java framework
- ✅ **Spring Data JPA** - Database operations
- ✅ **H2 In-Memory Database** - Easy setup and testing
- ✅ **JSP + JSTL** - Server-side rendering
- ✅ **Spring MVC** - Web layer architecture
- ✅ **Maven** - Dependency management and build tool

## 🛠️ Technology Stack

| Component | Technology |
|-----------|------------|
| **Backend Framework** | Spring Boot 3.2.0 |
| **Database** | H2 Database (In-Memory) |
| **ORM** | Spring Data JPA |
| **View Layer** | JSP + JSTL |
| **Build Tool** | Maven |
| **Java Version** | Java 17 |
| **Web Server** | Embedded Tomcat |

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── DemoApplication.java          # Main Spring Boot application
│   │   ├── controller/
│   │   │   ├── HomeController.java       # Root URL handler
│   │   │   ├── StudentController.java    # Student CRUD operations
│   │   │   └── CourseController.java     # Course CRUD operations
│   │   ├── entity/
│   │   │   ├── Student.java              # Student entity with validation
│   │   │   └── Course.java               # Course entity
│   │   ├── repository/
│   │   │   ├── StudentRepository.java    # Student data access
│   │   │   └── CourseRepository.java     # Course data access
│   │   └── service/
│   │       ├── StudentService.java       # Student business logic
│   │       └── CourseService.java        # Course business logic
│   └── resources/
│       ├── application.properties        # Application configuration
│       ├── META-INF/resources/
│       │   ├── style.css                # Custom CSS styling
│       │   └── WEB-INF/jsp/             # JSP view files
│       │       ├── students.jsp         # Student list page
│       │       ├── add-student.jsp      # Add student form
│       │       ├── update-student.jsp   # Edit student form
│       │       ├── courses.jsp          # Course list page
│       │       ├── add-course.jsp       # Add course form
│       │       └── update-course.jsp    # Edit course form
└── test/                                # Unit tests
```

## 🗄️ Database Schema

### Student Entity
```java
- id (Long, Primary Key, Auto-generated)
- name (String, Required)
- email (String, Required, Unique, Email validation)
- version (Integer, Optimistic locking)
- courses (Many-to-Many relationship with Course)
```

### Course Entity
```java
- id (Long, Primary Key, Auto-generated)
- title (String, Required)
- code (String, Required, Unique)
- students (Many-to-Many relationship with Student)
```

### Relationship
- **student_course** junction table manages the many-to-many relationship

## 🚀 How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Steps to Run
1. **Clone the repository**:
   ```bash
   git clone https://github.com/lokeshkashyap22/BDA_Assignment.git
   cd BDA_Assignment
   ```

2. **Build the project**:
   ```bash
   mvn clean package
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   - **Main Application**: http://localhost:8080
   - **H2 Database Console**: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: (leave empty)

## 📱 Application Walkthrough

### 1. Home Page
- Automatically redirects to Students list
- Clean, professional interface

### 2. Student Management
- **View Students**: `/students/list` - Shows all students with their enrolled courses
- **Add Student**: `/students/add` - Form to add new student with course selection
- **Edit Student**: `/students/edit/{id}` - Update student details and course enrollments

### 3. Course Management
- **View Courses**: `/courses/list` - Shows all courses with enrolled students
- **Add Course**: `/courses/add` - Form to add new course
- **Edit Course**: `/courses/edit/{id}` - Update course details

### 4. Sample Data
The application automatically creates:
- **10 Courses**: CSE101 to CSE110 (Course 1 to Course 10)
- **10 Students**: Student 1 to Student 10 (s1@example.edu to s10@example.edu)
- Each student is enrolled in 2 courses

## 🧪 Testing

### Unit Tests Included
- `StudentRepositoryTest.java` - Tests for student data operations
- `StudentServiceTest.java` - Tests for student business logic
- `CourseRepositoryTest.java` - Tests for course data operations
- `CourseServiceTest.java` - Tests for course business logic

### Run Tests
```bash
mvn test
```

## 📊 Key Learning Outcomes Demonstrated

1. **Spring Boot Architecture** - Modern Java application development
2. **Database Design** - Many-to-many relationships, JPA entities
3. **Web Development** - MVC pattern, JSP templating
4. **Data Validation** - Form validation, email validation
5. **Testing** - Unit testing with JUnit and Mockito
6. **Version Control** - Git repository management
7. **Build Tools** - Maven dependency management

## 🎨 User Interface Features

- **Responsive Design** - Works on desktop and mobile
- **Professional Styling** - Clean, modern CSS
- **Form Validation** - Client and server-side validation
- **Success/Error Messages** - User feedback for operations
- **Navigation** - Easy navigation between sections

## 📝 Configuration Files

### application.properties
```properties
# JSP Configuration
spring.mvc.view.prefix=/WEB-INF/jsp/
spring.mvc.view.suffix=.jsp

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
```

## 🤝 Contributing
This is a university assignment project. For educational purposes only.

## 📞 Contact
- **Student**: Lokesh Kashyap
- **GitHub**: https://github.com/lokeshkashyap22
- **Repository**: https://github.com/lokeshkashyap22/BDA_Assignment.git

---
**Note**: This project demonstrates practical implementation of Spring Boot concepts for Big Data Analytics coursework, showcasing full-stack web development with Java technologies.
