import java.io.IOException;
import java.util.ArrayList;

/**
 * Holds the list of students and performs all operations on it.
 * Every change is saved to the file immediately.
 */
public class StudentManager {

    private final ArrayList<Student> students;
    private final StudentFileHandler fileHandler;

    // Loads the saved records when the manager is created
    public StudentManager(StudentFileHandler fileHandler) throws IOException {
        this.fileHandler = fileHandler;
        this.students = fileHandler.loadStudents();

        // A hand-edited file could contain the same ID twice
        for (int i = 0; i < students.size(); i++) {
            if (findStudent(students.get(i).getId()) != students.get(i)) {
                throw new IOException("Duplicate ID in file: " + students.get(i).getId());
            }
        }
    }

    public int getStudentCount() {
        return students.size();
    }

    // Returns the matching student, or null if there is none.
    // "s101" and "S101" are treated as the same ID.
    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id.trim())) {
                return s;
            }
        }
        return null;
    }

    // Returns false if the ID is already used
    public boolean addStudent(Student student) throws IOException {
        if (findStudent(student.getId()) != null) {
            return false;
        }
        students.add(student);
        try {
            fileHandler.saveStudents(students);
        } catch (IOException e) {
            students.remove(student); // undo, so memory matches the file
            throw e;
        }
        return true;
    }

    // Returns false if the ID does not exist
    public boolean updateStudent(String id, String name, String department,
                                 int age, double marks) throws IOException {
        Student student = findStudent(id);
        if (student == null) {
            return false;
        }

        // Remember the old values in case saving fails
        String oldName = student.getName();
        String oldDepartment = student.getDepartment();
        int oldAge = student.getAge();
        double oldMarks = student.getMarks();

        student.setName(name);
        student.setDepartment(department);
        student.setAge(age);
        student.setMarks(marks);

        try {
            fileHandler.saveStudents(students);
        } catch (IOException e) {
            student.setName(oldName);
            student.setDepartment(oldDepartment);
            student.setAge(oldAge);
            student.setMarks(oldMarks);
            throw e;
        }
        return true;
    }

    // Returns false if the ID does not exist
    public boolean deleteStudent(String id) throws IOException {
        Student student = findStudent(id);
        if (student == null) {
            return false;
        }

        int position = students.indexOf(student);
        students.remove(position);
        try {
            fileHandler.saveStudents(students);
        } catch (IOException e) {
            students.add(position, student); // put it back
            throw e;
        }
        return true;
    }

    // Returns 0 when there are no students (avoids dividing by zero)
    public double calculateClassAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        return total / students.size();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printHeader();
        for (Student s : students) {
            printRow(s);
        }
        System.out.println("Total students: " + students.size());
    }

    // static: printing a header or a row does not depend on the list
    public static void printHeader() {
        System.out.printf("%-10s %-20s %-12s %-4s %-6s %-5s%n",
                "ID", "Name", "Department", "Age", "Marks", "Grade");
        System.out.println("--------------------------------------------------------------");
    }

    public static void printRow(Student s) {
        System.out.printf("%-10s %-20s %-12s %-4d %-6.2f %-5c%n",
                s.getId(), s.getName(), s.getDepartment(),
                s.getAge(), s.getMarks(), s.getGrade());
    }
}
