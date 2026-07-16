# 🎓 Student Management System REST API

A **Spring Boot REST API** built using **Java**, **Spring Boot**, **Spring Data JPA**, **MySQL**, and **Gradle (Groovy DSL)**. This project demonstrates complete CRUD (Create, Read, Update, Delete) operations on student records following RESTful API principles.

---

# 🚀 Features

- ➕ Create a new student
- 🔍 Get a student by ID
- 📋 Retrieve all students
- ✏️ Update complete student details
- 📝 Update only the student's name (PATCH)
- ❌ Delete a student by ID
- 🗑️ Delete all students
- 💾 MySQL Database Integration
- 🌐 RESTful API Design
- 📦 Built using Gradle (Groovy DSL)

---

# 🛠️ Tech Stack

| Technology | Version |
|------------|----------|
| Java | 17+ |
| Spring Boot | 3.x |
| Spring Web | Latest |
| Spring Data JPA | Latest |
| MySQL | 8.x |
| Gradle | Groovy DSL |

---

# 📁 Project Structure

```text
student-management-system
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── org.example.studentmanagementsystem
│   │   │       ├── controller
│   │   │       ├── service
│   │   │       ├── repository
│   │   │       ├── entities
│   │   │       └── StudentManagementSystemApplication.java
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │       └── ...
│   │
│   └── test
│
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

---

# ⚙️ Database Configuration

Update your `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

# 📄 Gradle Dependencies

```groovy
dependencies {

    implementation 'org.springframework.boot:spring-boot-starter-web'

    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'

    runtimeOnly 'com.mysql:mysql-connector-j'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}
```

---

# 📦 Student Entity

```java
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;

    private String name;

    private String email;

    private String collegeName;

}
```

---

# 📌 REST API Endpoints

## 1. Create Student

**POST**

```
/api/v1/students
```

### Request Body

```json
{
    "name":"Abhilash Panja",
    "email":"abhilash@gmail.com",
    "collegeName":"CMR Technical Campus"
}
```

### Response

```
201 CREATED
```

---

## 2. Get Student By ID

**GET**

```
/api/v1/students/{studentId}
```

Example

```
GET /api/v1/students/1
```

### Success

```
200 OK
```

### Failure

```
404 NOT FOUND
```

---

## 3. Get All Students

**GET**

```
/api/v1/students
```

### Success

```
200 OK
```

Example Response

```json
[
  {
    "studentId":1,
    "name":"Abhilash Panja",
    "email":"abhilash@gmail.com",
    "collegeName":"CMR Technical Campus"
  },
  {
    "studentId":2,
    "name":"John Doe",
    "email":"john@gmail.com",
    "collegeName":"Stanford University"
  }
]
```

---

## 4. Update Student Details

**PUT**

```
/api/v1/students/{studentId}
```

### Request Body

```json
{
    "name":"Rahul Sharma",
    "email":"rahul@gmail.com",
    "collegeName":"IIT Hyderabad"
}
```

### Success

```
200 OK
```

### Failure

```
404 NOT FOUND
```

---

## 5. Update Student Name

**PATCH**

```
/api/v1/students/{studentId}?studentName=Rahul
```

### Success

```
200 OK
```

### Failure

```
404 NOT FOUND
```

---

## 6. Delete Student

**DELETE**

```
/api/v1/students/{studentId}
```

### Success

```
204 NO CONTENT
```

### Failure

```
404 NOT FOUND
```

---

## 7. Delete All Students

**DELETE**

```
/api/v1/students
```

### Success

```
204 NO CONTENT
```

---

# 📚 HTTP Status Codes Used

| Status Code | Meaning |
|-------------|---------|
| 200 OK | Request processed successfully |
| 201 Created | Resource created successfully |
| 204 No Content | Resource deleted successfully |
| 400 Bad Request | Invalid request |
| 404 Not Found | Resource not found |
| 500 Internal Server Error | Unexpected server error |

---

# ▶️ Running the Project

## 1. Clone the Repository

```bash
git clone https://github.com/your-username/student-management-system.git
```

---

## 2. Navigate to the Project

```bash
cd student-management-system
```

---

## 3. Build the Project

### Linux / macOS

```bash
./gradlew build
```

### Windows

```bash
gradlew.bat build
```

---

## 4. Run the Application

### Linux / macOS

```bash
./gradlew bootRun
```

### Windows

```bash
gradlew.bat bootRun
```

Application will start at:

```
http://localhost:8080
```

---

# 🧪 API Testing

You can test the APIs using:

- Postman
- IntelliJ HTTP Client
- cURL
- Bruno
- Insomnia

---

# 🏗️ Architecture

```
               Client
                  │
                  ▼
          Student Controller
                  │
                  ▼
           Student Service
                  │
                  ▼
        Spring Data JPA Repository
                  │
                  ▼
               MySQL Database
```

---

# 🔄 CRUD Flow

```
HTTP Request
      │
      ▼
Controller
      │
      ▼
Service
      │
      ▼
Repository
      │
      ▼
Database
      │
      ▼
Repository
      │
      ▼
Service
      │
      ▼
Controller
      │
      ▼
HTTP Response
```

---

# 📸 Sample JSON

```json
{
    "name":"Sophia Williams",
    "email":"sophia@gmail.com",
    "collegeName":"University of California"
}
```

---

# 🔮 Future Improvements

- ✅ Bean Validation (`@Valid`)
- ✅ Global Exception Handling
- ✅ DTO Pattern
- ✅ Pagination & Sorting
- ✅ Search APIs
- ✅ Swagger / OpenAPI Documentation
- ✅ Logging (SLF4J + Logback)
- ✅ Unit Testing (JUnit & Mockito)
- ✅ Integration Testing
- ✅ Spring Security
- ✅ JWT Authentication
- ✅ Docker Support
- ✅ CI/CD Pipeline
- ✅ Role-Based Authorization
- ✅ API Versioning

---

# 👨‍💻 Author

**Abhilash Panja**

Java Backend Developer

- Java
- Spring Boot
- Spring Data JPA
- REST APIs
- MySQL
- Gradle

---

## ⭐ If you found this project helpful, consider giving it a Star!