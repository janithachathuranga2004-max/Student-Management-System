# Student Management System

A console-based Student Management System developed using Java and MySQL. This project allows users to manage student records through CRUD operations (Create, Read, Update, Delete).

## About the Project

The Student Management System is a Java-based application designed to manage student information efficiently.

It uses JDBC to connect Java with a MySQL database and Maven to manage project dependencies.

## Features

- Add new student records
- View all registered students
- Search students by ID
- Update existing student details
- Delete student records
- Store student information in a MySQL database
- Use PreparedStatement for database operations
- Handle database connections using JDBC

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| MySQL | Database Management |
| JDBC | Database Connectivity |
| Maven | Dependency Management |
| Git & GitHub | Version Control |

## Project Structure

```text
Student-Management-System/
│
├── database/
│   └── student_management.sql
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── janitha/
│                   └── studentmanagement/
│                       ├── DBConnection.java
│                       ├── Main.java
│                       ├── Student.java
│                       └── StudentDAO.java
│
├── .gitignore
├── pom.xml
└── README.md
```

## Database Setup

1. Start MySQL using XAMPP or MySQL Server.
2. Open phpMyAdmin.
3. Select the Import option.
4. Import the `database/student_management.sql` file.
5. The database and students table will be created automatically.

### Database Configuration

Open the following file:

`src/main/java/com/janitha/studentmanagement/DBConnection.java`

Configure your database connection:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/student_management";

private static final String USER = "root";

private static final String PASSWORD = "";
```

Update the username and password according to your MySQL configuration.

## How to Run the Project

### Requirements

- JDK 17 or later
- Apache Maven
- MySQL Server or XAMPP
- Java IDE or Command Prompt

### Step 1: Clone the Repository

```bash
git clone https://github.com/janithachathuranga2004-max/Student-Management-System.git
```

### Step 2: Open the Project

```bash
cd Student-Management-System
```

### Step 3: Compile the Project

```bash
mvn clean compile
```

### Step 4: Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.janitha.studentmanagement.Main"
```

## Application Menu

```text
==================================
     STUDENT MANAGEMENT SYSTEM
==================================

----------- MAIN MENU -----------
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
0. Exit
---------------------------------
Enter your choice:
```

## Database Operations

This project implements the four main CRUD operations:

| Operation | Description |
|---|---|
| Create | Add new student records |
| Read | View and search student records |
| Update | Modify existing student information |
| Delete | Remove student records |

## Concepts Learned

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Java Database Connectivity (JDBC)
- MySQL Database Management
- CRUD Operations
- PreparedStatement
- Maven Project Management

## Developer

**M.A. Janitha Chathuranga**

BICT Undergraduate  
University of Vavuniya

- GitHub: https://github.com/janithachathuranga2004-max
- LinkedIn: https://lk.linkedin.com/in/rj-covers-334a0a369

---

If you find this project useful, feel free to explore the source code.

**Developed as a learning project using Java and MySQL.**