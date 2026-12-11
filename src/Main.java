import java.io.IOException;
import java.util.Scanner;

/**
 * Starting point of the program. Shows the menu, reads input,
 * and asks StudentManager to do the work.
 */
public class Main {

    // One Scanner for the whole program
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentFileHandler fileHandler = new StudentFileHandler();
        StudentManager manager;

        try {
            manager = new StudentManager(fileHandler);
        } catch (IOException e) {
            System.out.println("Could not load records: " + e);
            System.out.println("Fix this file and run again: " + fileHandler.getFileLocation());
            return; // do not continue, or a save could overwrite the records
        }

        System.out.println("Loaded " + manager.getStudentCount() + " student(s) from "
                + fileHandler.getFileLocation());

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Enter your choice: ");

            try {
                switch (choice) {
                    case "1" -> addStudent(manager);
                    case "2" -> manager.displayAllStudents();
                    case "3" -> searchStudent(manager);
                    case "4" -> updateStudent(manager);
                    case "5" -> deleteStudent(manager);
                    case "6" -> showClassAverage(manager);
                    case "7" -> running = false;
                    default -> System.out.println("Invalid choice. Enter a number from 1 to 7.");
                }
            } catch (IOException e) {
                System.out.println("Could not save. No changes were made. Reason: " + e);
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add student");
        System.out.println("2. Display all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Show class average");
        System.out.println("7. Exit");
    }

    // ---------- One method for each menu operation ----------

    private static void addStudent(StudentManager manager) throws IOException {
        String id = readText("Student ID: ");
        if (manager.findStudent(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        String name = readText("Name: ");
        String department = readText("Department: ");
        int age = readAge("Age (15-100): ", null);
        double marks = readMarks("Marks (0-100): ", null);

        if (manager.addStudent(new Student(id, name, department, age, marks))) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with this ID already exists.");
        }
    }

    private static void searchStudent(StudentManager manager) {
        Student student = manager.findStudent(readText("Student ID to search: "));
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            StudentManager.printHeader();
            StudentManager.printRow(student);
        }
    }

    private static void updateStudent(StudentManager manager) throws IOException {
        Student student = manager.findStudent(readText("Student ID to update: "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Press Enter to keep the value shown in [brackets].");

        String name = readOptionalText("Name [" + student.getName() + "]: ", student.getName());
        String department = readOptionalText(
                "Department [" + student.getDepartment() + "]: ", student.getDepartment());
        int age = readAge("Age [" + student.getAge() + "]: ", student.getAge());
        double marks = readMarks("Marks [" + student.getMarks() + "]: ", student.getMarks());

        manager.updateStudent(student.getId(), name, department, age, marks);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent(StudentManager manager) throws IOException {
        Student student = manager.findStudent(readText("Student ID to delete: "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        String answer = readLine("Delete " + student.getName() + "? (y/n): ");
        if (answer.equalsIgnoreCase("y")) {
            manager.deleteStudent(student.getId());
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void showClassAverage(StudentManager manager) {
        if (manager.getStudentCount() == 0) {
            System.out.println("No student records found.");
        } else {
            System.out.printf("Class average: %.2f%n", manager.calculateClassAverage());
        }
    }

    // ---------- Input helpers ----------

    // We always read a whole line. This avoids the common bug where
    // nextInt() leaves the Enter key behind for the next nextLine().
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) { // input was closed (for example Ctrl+Z)
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // Repeats until the text is not empty and has no '|'
    private static String readText(String prompt) {
        while (true) {
            String text = readLine(prompt);
            if (Student.isValidText(text)) {
                return text;
            }
            System.out.println("This cannot be empty or contain the | symbol.");
        }
    }

    private static String readOptionalText(String prompt, String currentValue) {
        while (true) {
            String text = readLine(prompt);
            if (text.isEmpty()) {
                return currentValue;
            }
            if (Student.isValidText(text)) {
                return text;
            }
            System.out.println("This cannot contain the | symbol.");
        }
    }

    // currentValue is null when adding (a value is required).
    // Integer (not int) is used because only Integer can be null.
    private static int readAge(String prompt, Integer currentValue) {
        while (true) {
            String text = readLine(prompt);
            if (text.isEmpty() && currentValue != null) {
                return currentValue;
            }
            try {
                int age = Integer.parseInt(text);
                if (Student.isValidAge(age)) {
                    return age;
                }
                System.out.println("Age must be between 15 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readMarks(String prompt, Double currentValue) {
        while (true) {
            String text = readLine(prompt);
            if (text.isEmpty() && currentValue != null) {
                return currentValue;
            }
            try {
                double marks = Double.parseDouble(text);
                if (Student.isValidMarks(marks)) {
                    return marks;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
