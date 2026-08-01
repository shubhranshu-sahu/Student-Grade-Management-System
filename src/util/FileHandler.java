package util;

import model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static List<Student> loadStudents(String filePath) {
        List<Student> students = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                Student student = Student.fromFileString(line);
                if (student != null) {
                    students.add(student);
                }
            }
        } catch (IOException e) {
            ConsoleUI.printError("Failed to load students file: " + e.getMessage());
        }
        return students;
    }

    public static boolean saveStudents(List<Student> students, String filePath) {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("# RollNo, Name, Math, Science, English, Hindi, CompSci");
            writer.newLine();
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            ConsoleUI.printError("Failed to save students data: " + e.getMessage());
            return false;
        }
    }

    public static boolean exportReport(String reportContent, String filePath) {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(reportContent);
            return true;
        } catch (IOException e) {
            ConsoleUI.printError("Failed to export report: " + e.getMessage());
            return false;
        }
    }
}
