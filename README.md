# Student Management System

A menu-driven console application written in Core Java (JDK 17 or newer).
No frameworks, no database, no Maven or Gradle. Records are stored in a text file.

## 1. Project structure

```
StudentManagementSystem/
|-- src/
|   |-- Main.java                 menu and user input
|   |-- Student.java              one student
|   |-- StudentManager.java       list of students and operations on it
|   |-- StudentFileHandler.java   reading and writing the file
|-- data/
|   |-- students.txt              saved records (starts empty)
|-- README.md
```

Each student has one marks value, so menu option 6 shows the **class average**.

## 2. Setup on Windows with VS Code

1. Install JDK 17 or newer (for example Eclipse Temurin from adoptium.net).
   In the installer, enable **Add to PATH** and **Set JAVA_HOME**.
2. Install Visual Studio Code.
3. In VS Code, open Extensions (Ctrl+Shift+X) and install **Extension Pack for Java**.
4. Extract the project ZIP.
5. Choose **File > Open Folder** and select the `StudentManagementSystem` folder
   (the one that directly contains `src` and `data`).
6. Open a terminal with **Terminal > New Terminal**.

### Check the JDK

```
java -version
javac -version
```

Both should show 17 or higher. If `javac` is "not recognized", the JDK `bin` folder
is not on PATH. Reinstall with that option enabled, then restart VS Code.

### Compile

```
javac -d out src/*.java
```

`-d out` puts the compiled `.class` files in an `out` folder.

### Run

```
java -cp out Main
```

`-cp out` tells Java where to find the classes. `Main` is the class with the `main` method.

**Always run from the `StudentManagementSystem` folder.** The file path `data/students.txt`
is relative to the folder you run from. The program prints the full path at startup,
so you can check which file it is using. Compile again after every code change.

## 3. Sample input and output

Text after each prompt is what the user types. The menu is shown only once here.

```
Loaded 0 student(s) from C:\...\StudentManagementSystem\data\students.txt

===== Student Management System =====
1. Add student
2. Display all students
3. Search student by ID
4. Update student
5. Delete student
6. Show class average
7. Exit
Enter your choice: 1
Student ID: S101
Name: Asha Rao
Department: AIML
Age (15-100): abc
Please enter a whole number.
Age (15-100): 20
Marks (0-100): 101
Marks must be between 0 and 100.
Marks (0-100): 91.5
Student added successfully.

Enter your choice: 1
Student ID: s101
A student with this ID already exists.

Enter your choice: 2
ID         Name                 Department   Age  Marks  Grade
--------------------------------------------------------------
S101       Asha Rao             AIML         20   91.50  A
Total students: 1

Enter your choice: 6
Class average: 91.50

Enter your choice: 7
Goodbye!
```

## 4. How the program works

### How it starts
1. Java runs the `main` method in `Main`.
2. `main` creates a `StudentFileHandler`.
3. It creates a `StudentManager` and gives it the file handler.
4. The manager's constructor loads all saved students from the file.
5. A `while` loop shows the menu until you choose 7.

### How the classes talk to each other

```
You --> Main --> StudentManager --> StudentFileHandler --> students.txt
                      |
                      +--> ArrayList of Student objects
```

`Main` only talks to the user. It calls methods such as `manager.addStudent(student)`.
The manager does the work and returns a result (`true`, `false`, or a `Student`),
and `Main` prints a message.

### How Student objects are created

```java
Student student = new Student("S101", "Asha Rao", "AIML", 20, 91.5);
```

`new` creates an object and runs the constructor, which checks and stores each value.
This happens in two places: when you add a student, and when a line is read from the file.

### How ArrayList stores them
`ArrayList<Student>` is a list that grows and shrinks automatically. It holds references
to `Student` objects. We use `add` to insert, `remove` to delete, `size` to count,
and a `for` loop to visit every student.

### What each menu option does

| Option | What happens |
|---|---|
| 1 Add | Reads the ID and rejects a duplicate, reads the other fields, creates a `Student`, adds it to the list, saves |
| 2 Display | Loops over the list and prints one row per student with the grade |
| 3 Search | `findStudent` compares IDs one by one and returns the student or `null` |
| 4 Update | Finds the student, reads new values (Enter keeps the old one), calls setters, saves. The ID cannot change |
| 5 Delete | Finds the student, asks y/n, removes it from the list, saves |
| 6 Average | Adds all marks and divides by the number of students |
| 7 Exit | Ends the loop. Nothing is lost because every change was already saved |

Grades: A is 90 and above, B is 80 to below 90, C is 70 to below 80,
D is 60 to below 70, F is below 60. So 89.5 is a B.

## 5. Responsibility of each file

- **Student.java**: the blueprint of a student. Private fields, constructor, getters,
  setters with validation, and `getGrade()`. The grade is calculated when needed,
  so it can never disagree with the marks.
- **StudentManager.java**: owns the `ArrayList`. Add, find, update, delete, average,
  display, and duplicate ID prevention (ignoring upper/lower case).
- **StudentFileHandler.java**: the only class that knows about the file and its format.
- **Main.java**: the menu, reading input, and showing messages.

## 6. How file persistence works

Objects in an `ArrayList` live in memory and disappear when the program ends.
To keep them, each student is written as one line of text:

```
S101|Asha Rao|AIML|20|91.5
```

- **Loading:** read line by line, `split` each line at `|`, convert age and marks to
  numbers, create a `Student`, add it to the list.
- **Saving:** after every add, update or delete, write the whole list to `students.tmp`,
  then move it over `students.txt`. If writing fails, the old file is still there.
- **Failed save:** the manager undoes the change in memory, so memory and file stay the same.
- **Damaged file:** if a line is invalid or an ID appears twice, the program shows the
  problem and stops, so that nothing gets overwritten.

Because `|` separates the fields, it is not allowed inside an ID, name or department.
Use English letters for names; other scripts may not display correctly in a Windows terminal.

## 7. Java and OOP concepts used

| Concept | Meaning | Where |
|---|---|---|
| Class | A blueprint | `Student` |
| Object | A real thing built from a class | `new Student(...)` |
| Encapsulation | Keep data private and control access through methods | `Student` fields and setters |
| Abstraction (simple form) | Use a method without knowing its inner steps | `Main` calls `addStudent` and never touches the file |
| Constructor | Sets up a new object | `Student(...)`, `StudentManager(...)` |
| Composition | One object holds and uses others | `StudentManager` has a file handler and a list |
| `this` | The current object | `this.name = name.trim()` |
| `static` | Belongs to the class, not to one object | `Student.isValidAge`, `printRow`, input helpers |
| `final` | The variable cannot be reassigned | `Student.id` |
| Exception handling | React to errors without crashing | `try/catch` for `NumberFormatException`, `IOException` |
| try-with-resources | Closes a file automatically | `StudentFileHandler` |

Inheritance, interfaces and run-time polymorphism are **not** used, because this
project does not need them. Say so honestly if asked, and learn them separately.

`case "1" -> ...` is the newer `switch` style (Java 14+). It needs no `break`.

## 8. Manual testing checklist

- [ ] Starts with an empty `students.txt` and shows "Loaded 0 student(s)"
- [ ] Option 2 and option 6 on an empty list show "No student records found."
- [ ] Add a valid student
- [ ] Empty ID is rejected
- [ ] Duplicate ID is rejected, including different case (`s101`)
- [ ] Age `abc`, `5` and `200` are rejected
- [ ] Marks `-1`, `101` and `xyz` are rejected; `0` and `100` are accepted
- [ ] Marks 90, 80, 70, 60, 59 give grades A, B, C, D, F
- [ ] Menu input `9`, `abc` and an empty line do not crash
- [ ] Search finds an existing ID and reports a missing one
- [ ] Update one field and press Enter for the rest
- [ ] Delete with `n` keeps the record; delete with `y` removes it
- [ ] Class average matches your own calculation
- [ ] Exit, run again, and confirm that adds, updates and deletes were kept

## 9. Likely interview questions

**Why ArrayList and not an array?** An array has a fixed size. An ArrayList grows as needed.

**Why are fields private?** So that other code cannot set invalid values such as marks of 500.

**Why not use `nextInt()`?** It leaves the newline in the input, so the next `nextLine()`
returns an empty string. I read whole lines and convert them with `Integer.parseInt`.

**Why `equalsIgnoreCase` and not `==`?** `==` checks whether two references point to the
same object. `equalsIgnoreCase` compares the text.

**What is the time complexity of search?** O(n), because it checks students one by one.

**How would you make search faster?** Use a `HashMap` with the ID as the key.

**What are the limitations?** One user at a time, one marks value per student, and the whole
file is rewritten on every change. A database with JDBC would be the next step.
