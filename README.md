# Student Management System (Java + MySQL)

A beginner-friendly console application to manage student records. It demonstrates Java OOP, JDBC, MySQL, and CRUD operations.

## Features

- Add a student
- View all students
- Search a student by ID
- Update student details
- Delete a student
- Uses `PreparedStatement` for database queries

## Technologies

- Java 17
- MySQL
- JDBC (MySQL Connector/J)
- Maven

## Requirements

1. JDK 17 or newer
2. MySQL Server (XAMPP users can start MySQL from the XAMPP Control Panel)
3. IntelliJ IDEA, Eclipse, or another Java IDE
4. Maven support in your IDE

## Database setup

1. Start MySQL.
2. Open phpMyAdmin or the MySQL command line.
3. Run the SQL script in `database/student_management.sql`.
4. This creates the `student_management` database and `students` table.

## Configure database connection

Open:

`src/main/java/com/janitha/studentmanagement/DBConnection.java`

Check these settings:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/student_management";
private static final String USER = "root";
private static final String PASSWORD = "";
```

Change `USER` and `PASSWORD` if your MySQL account uses different login details.

## Run the project

### Using IntelliJ IDEA

1. Open the project folder.
2. Allow Maven to download the MySQL Connector/J dependency.
3. Make sure MySQL is running and the database has been created.
4. Open `Main.java`.
5. Run the `main()` method.

### Using Maven terminal

Run this command from the project folder:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.janitha.studentmanagement.Main"
```

If your Maven setup does not have the exec plugin configured, run `Main.java` directly from your IDE.

## Project structure

```text
Student-Management-System-Java-MySQL/
├── database/
│   └── student_management.sql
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
├── .gitignore
├── pom.xml
└── README.md
```

## Concepts demonstrated

- **Class and Object:** `Student` represents a student record.
- **Encapsulation:** Student fields are private and accessed using getters.
- **JDBC:** Java connects to MySQL through `DBConnection`.
- **CRUD:** Create, Read, Update, and Delete operations are implemented in `StudentDAO`.
- **PreparedStatement:** Values are passed safely as parameters.

## Notes

- Student email addresses must be unique because the database has a UNIQUE constraint.
- This is an educational project. It is a console-based starter project, not a production student information system.
- Do not upload database passwords or other private credentials to GitHub.
