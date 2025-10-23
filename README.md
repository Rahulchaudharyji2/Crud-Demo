# CRUD Demo with Spring Boot, JPA, H2, Pagination & Sorting

This project demonstrates a simple **CRUD** (Create, Read, Update, Delete) REST API using **Spring Boot**, **Spring Data JPA**, and **H2 in-memory database**, with built-in **pagination** and **sorting**.

## 📂 Project Structure

```
crud-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── crud_demo/
│   │   │               ├── CrudDemoApplication.java
│   │   │               ├── controller/
│   │   │               │   └── StudentController.java
│   │   │               ├── entity/
│   │   │               │   └── Student.java
│   │   │               ├── repository/
│   │   │               │   └── StudentRepository.java
│   │   │               └── service/
│   │   │                   └── StudentService.java
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
└── README.md
```

---

## 🗂️ Main Files & Responsibilities

### 1. `pom.xml`
- Declares dependencies for Spring Boot, JPA, H2, and Web.
- Example dependencies:
  - `spring-boot-starter-data-jpa`: JPA + Hibernate ORM
  - `spring-boot-starter-web`: REST API support
  - `com.h2database:h2`: In-memory database for dev/testing

### 2. `application.properties`
- Configures H2 console, datasource, and JPA behaviors.
- Example:
  ```
  spring.h2.console.enabled=true
  spring.h2.console.path=/h2-console
  spring.datasource.url=jdbc:h2:mem:testdb
  spring.jpa.show-sql=true
  spring.jpa.hibernate.ddl-auto=update
  ```

### 3. `entity/Student.java`
- Represents the database table (`student`).
- Uses JPA annotations (`@Entity`, `@Id`, `@GeneratedValue`).
- Fields: `id`, `name`, `city`.

### 4. `repository/StudentRepository.java`
- Extends `JpaRepository<Student, Long>`.
- Provides basic CRUD & pagination/sorting out of the box.

### 5. `service/StudentService.java`
- Business logic layer (optional, but good practice).
- Methods: save, get (by id), delete, getAll (with pagination).

### 6. `controller/StudentController.java`
- Maps HTTP requests to service methods.
- REST endpoints:
  - `POST /students`: Create student
  - `GET /students/{id}`: Get by id
  - `PUT /students/{id}`: Update
  - `DELETE /students/{id}`: Delete
  - `GET /students`: List with pagination & sorting

### 7. `CrudDemoApplication.java`
- Main class with `public static void main`. Runs Spring Boot app.

---

## 🚀 How the Flow Works

1. **Client** (Postman, browser, frontend app) sends HTTP request to `/students` endpoint.
2. **Controller** receives request, calls relevant method in `StudentService`.
3. **Service** handles business logic, interacts with `StudentRepository`.
4. **Repository** talks to database (H2) using JPA/Hibernate.
5. **Entity** classes represent DB structure; Hibernate maps Java objects to DB rows automatically.
6. All configuration (DB, JPA) is handled by `application.properties`. H2 console available at `/h2-console`.

---

## ⚡ API Usage

### 1. Create Student
```http
POST /students
Content-Type: application/json

{
  "name": "Rahul",
  "city": "Delhi"
}
```

### 2. Get Student by ID
```http
GET /students/1
```

### 3. Update Student
```http
PUT /students/1
Content-Type: application/json

{
  "name": "Rahul Kumar",
  "city": "Gurgaon"
}
```

### 4. Delete Student
```http
DELETE /students/1
```

### 5. List Students (with Pagination & Sorting)
```http
GET /students?page=0&size=5&sortBy=name
```
- `page`: Page number (starts at 0)
- `size`: How many per page (default 3)
- `sortBy`: Field to sort by (like `name` or `id`)

---

## 🖥️ H2 Console (In-Memory DB Viewer)

- URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- No password

---

## 📝 Summary Table

| Layer         | File/Folder                 | What it does                                    |
|---------------|----------------------------|--------------------------------------------------|
| Config        | application.properties     | DB, JPA, H2 console settings                     |
| Entity        | entity/Student.java        | Student table structure                          |
| Repository    | repository/StudentRepository.java | DB CRUD, pagination, sorting              |
| Service       | service/StudentService.java| Business logic, talking to repo                  |
| Controller    | controller/StudentController.java | API endpoints                            |
| Main          | CrudDemoApplication.java   | Bootstraps the application                       |

---

## 💡 Tips

- You don’t need to create the DB table manually—JPA auto-creates it from your `@Entity` class.
- Pagination & sorting are built into Spring Data JPA; use query params like `page`, `size`, and `sortBy`.
- H2 DB is in-memory; data will be lost on app restart (good for testing/demo).
- If you change the entity, restart the app to see updates in H2.

---

## 🛠️ Getting Started (Quick Steps)
1. **Clone or download** the project.
2. Open in **IntelliJ IDEA** or your favorite IDE.
3. Run `CrudDemoApplication.java`.
4. Use Postman or browser to hit API endpoints.
5. Access H2 DB at `/h2-console` (see credentials above).

---

## 🤔 Questions?

If you’re stuck or want to learn more:
- Read code comments
- Search [Spring Boot documentation](https://spring.io/projects/spring-boot)
- Ask your questions!

---
