package util;

import model.Student;
import java.util.List;

public class Validator {

    public static boolean isValidRollNumber(int rollNo) {
        return rollNo > 0;
    }

    public static boolean isDuplicateRollNumber(int rollNo, List<Student> students) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNo) {
                return true;
            }
        }
        return false;
    }

    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.trim().matches("^[a-zA-Z\\s.]+$");
    }

    public static boolean isValidMarks(double marks) {
        return marks >= 0.0 && marks <= Student.MAX_MARKS_PER_SUBJECT;
    }
}
