import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/**
 * Reads and writes the text file. One line = one student:
 * id|name|department|age|marks
 */
public class StudentFileHandler {

    // Relative paths: they start from the folder where you run the program
    private final Path filePath = Paths.get("data", "students.txt");
    private final Path tempPath = Paths.get("data", "students.tmp");

    public String getFileLocation() {
        return filePath.toAbsolutePath().toString();
    }

    // Reads every line of the file and turns it into a Student object
    public ArrayList<Student> loadStudents() throws IOException {
        ArrayList<Student> students = new ArrayList<>();

        if (Files.notExists(filePath)) {
            return students; // first run: nothing to load
        }

        // try-with-resources closes the reader automatically
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue; // ignore blank lines
                }
                try {
                    students.add(parseLine(line));
                } catch (IllegalArgumentException e) {
                    // Stop here. If we skipped the line, the next save would erase it.
                    throw new IOException("Bad record on line " + lineNumber + ": " + line);
                }
            }
        }
        return students;
    }

    // Converts "S101|Asha|AIML|20|91.5" into a Student object
    private Student parseLine(String line) {
        String[] parts = line.split("\\|", -1); // '|' is special in split, so escape it
        if (parts.length != 5) {
            throw new IllegalArgumentException("Expected 5 fields");
        }
        // parseInt and parseDouble throw NumberFormatException,
        // which is a kind of IllegalArgumentException
        int age = Integer.parseInt(parts[3]);
        double marks = Double.parseDouble(parts[4]);
        return new Student(parts[0], parts[1], parts[2], age, marks);
    }

    // Writes the whole list to a temporary file, then replaces the real file.
    // If writing fails halfway, the old students.txt is still there.
    public void saveStudents(ArrayList<Student> students) throws IOException {
        Files.createDirectories(filePath.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(tempPath, StandardCharsets.UTF_8)) {
            for (Student s : students) {
                writer.write(s.getId() + "|" + s.getName() + "|" + s.getDepartment()
                        + "|" + s.getAge() + "|" + s.getMarks());
                writer.newLine();
            }
        }
        Files.move(tempPath, filePath, StandardCopyOption.REPLACE_EXISTING);
    }
}
