/**
 * Represents ONE student.
 * All fields are private, so other classes must use the methods below.
 */
public class Student {

    private final String id;   // final: an ID never changes after creation
    private String name;
    private String department;
    private int age;
    private double marks;

    // Constructor: runs when we write "new Student(...)"
    public Student(String id, String name, String department, int age, double marks) {
        if (!isValidText(id)) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        this.id = id.trim();
        setName(name);
        setDepartment(department);
        setAge(age);
        setMarks(marks);
    }

    // ---------- Validation rules (static: they do not need a Student object) ----------

    // Text must not be empty and must not contain '|', which separates fields in the file
    public static boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty() && !text.contains("|");
    }

    public static boolean isValidAge(int age) {
        return age >= 15 && age <= 100;
    }

    public static boolean isValidMarks(double marks) {
        return marks >= 0 && marks <= 100;
    }

    // ---------- Getters ----------

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    // ---------- Setters (they reject bad values) ----------

    public void setName(String name) {
        if (!isValidText(name)) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name.trim();
    }

    public void setDepartment(String department) {
        if (!isValidText(department)) {
            throw new IllegalArgumentException("Invalid department");
        }
        this.department = department.trim();
    }

    public void setAge(int age) {
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Age must be between 15 and 100");
        }
        this.age = age;
    }

    public void setMarks(double marks) {
        if (!isValidMarks(marks)) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        this.marks = marks;
    }

    // The grade is calculated from marks, so we never store it
    public char getGrade() {
        if (marks >= 90) {
            return 'A';
        } else if (marks >= 80) {
            return 'B';
        } else if (marks >= 70) {
            return 'C';
        } else if (marks >= 60) {
            return 'D';
        }
        return 'F';
    }
}
