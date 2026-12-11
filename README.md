# Java Student Management System

A beginner-friendly **Core Java console application** designed to manage student records using Object-Oriented Programming (OOP) concepts, collections, input validation, and file handling.

The application allows users to perform basic student record management operations through an interactive menu. Student information is stored in a text file, allowing records to be retrieved even after restarting the application.

## Project Overview

The Student Management System provides a simple way to maintain student information, including student ID, name, department, age, and marks.

The project is developed using Core Java and follows a modular structure by separating the application into four classes, each responsible for a specific task.

## Features

- **Add Student:** Add new student records with validated information.
- **Display Students:** View all available student records.
- **Search Student:** Find a student using their ID.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove a student record with confirmation.
- **Duplicate ID Prevention:** Prevents duplicate student IDs without considering letter case.
- **Input Validation:** Validates student details, age, and marks.
- **Grade Calculation:** Calculates grades automatically based on student marks.
- **Class Average:** Calculates the average marks of all students.
- **File Persistence:** Saves student records in a text file and loads them when the application starts.

## Technologies Used

- Java 17
- Core Java
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner
- Java Exception Handling
- Java File Handling
- Java NIO

## OOP Concepts Demonstrated

| Concept | Application |
|---|---|
| Classes and Objects | Represents students and manages application operations |
| Encapsulation | Uses private fields with getters and setters |
| Constructors | Initializes student objects |
| Methods | Separates operations into reusable methods |
| Composition | StudentManager uses StudentFileHandler |
| Collections | Uses ArrayList to maintain student records |

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentManager.java
│   └── StudentFileHandler.java
│
├── data/
│   └── students.txt
│
├── out/
│   └── Compiled class files
│
└── README.md
```

## Class Responsibilities

### 1. Main.java
- Acts as the entry point of the application.
- Displays the interactive menu.
- Reads and validates user input.
- Calls the appropriate StudentManager methods.

### 2. Student.java
- Represents an individual student.
- Stores student details using private fields.
- Provides constructors, getters, and setters.
- Validates student information.
- Calculates grades based on marks.

### 3. StudentManager.java
- Maintains student records using ArrayList.
- Implements add, search, update, and delete operations.
- Displays student information.
- Calculates the class average.
- Coordinates file saving after record modifications.

### 4. StudentFileHandler.java
- Handles reading and writing student records.
- Loads previously saved records when the application starts.
- Saves records to a text file.
- Uses a temporary file during the save process.

## Validation Rules

| Field | Validation |
|---|---|
| Student ID | Cannot be empty; duplicate IDs are rejected |
| Name | Cannot be empty |
| Department | Cannot be empty |
| Age | Must be between 15 and 100 |
| Marks | Must be between 0 and 100 |

The pipe character (`|`) is reserved as the file's field separator.

## Grade Calculation

| Marks | Grade |
|---|---|
| 90 and above | A |
| 80–89.99 | B |
| 70–79.99 | C |
| 60–69.99 | D |
| Below 60 | F |

## How to Run the Project

### Prerequisites
- JDK 17 or newer
- VS Code or any Java-supported IDE
- Command Prompt or terminal

### Step 1: Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/java-student-management-system.git
```

### Step 2: Open the project folder

```bash
cd java-student-management-system
```

### Step 3: Compile the Java files

```bash
javac -d out src/*.java
```

### Step 4: Run the application

```bash
java -cp out Main
```

**Important:** Run the commands from the project root folder containing `src` and `data`, because the application uses a relative data-file path.

## Data Storage

Student records are stored in:

```text
data/students.txt
```

Each student record is stored in the following format:

```text
studentID|name|department|age|marks
```

Example:

```text
S101|Ravi|Computer Science|20|85.5
S102|Priya|Artificial Intelligence|21|92.0
```

The application loads existing records when it starts and saves successful record modifications to the file.

## Testing and Verification

The project was compiled and executed using **JDK 17**.

Functional testing in a temporary project copy covered:

- Adding multiple student records.
- Rejecting duplicate student IDs.
- Searching for existing and non-existing students.
- Updating and deleting student records.
- Handling invalid age and marks inputs.
- Handling invalid menu choices.
- Calculating class averages and grades.
- Saving and retrieving records after restarting the application.
- Handling a missing data file and malformed records.

The original data file was preserved during testing.

## Project Limitations

- Console-based application; no graphical user interface.
- Uses text-file storage instead of a database.
- Designed for single-user use.
- Does not include authentication or concurrent-access protection.
- No automated JUnit test suite is currently included.

## Learning Outcomes

Through this project, I practised:

- Applying Object-Oriented Programming principles in Java.
- Organizing code into multiple classes.
- Managing collections using ArrayList.
- Implementing CRUD operations.
- Validating user input.
- Handling exceptions.
- Reading and writing files in Java.
- Separating application logic from data storage.

## Future Enhancements

- Integrate a database such as MySQL.
- Develop a graphical user interface.
- Add student login and administrator functionality.
- Introduce automated unit testing.
- Improve file-storage reliability and concurrent-access handling.

## Author

**Hasini Marella**


GitHub: https://github.com/hasinimarella

---

*This project was developed as a learning project to strengthen my Core Java programming and Object-Oriented Programming skills.*
