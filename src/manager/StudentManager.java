package manager;

import model.Student;
import util.FileHandler;

import java.util.*;

public class StudentManager {
    public static final String DEFAULT_FILE_PATH = "data/students.txt";

    private final List<Student> students;
    private final String dataFilePath;

    public StudentManager() {
        this(DEFAULT_FILE_PATH);
    }

    public StudentManager(String dataFilePath) {
        this.dataFilePath = dataFilePath;
        this.students = FileHandler.loadStudents(dataFilePath);
        recalculateRanks();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> getRankedStudents() {
        List<Student> copy = new ArrayList<>(students);
        copy.sort(Comparator.comparingInt(Student::getRank));
        return copy;
    }

    public boolean addStudent(Student student) {
        students.add(student);
        recalculateRanks();
        return save();
    }

    public Student findStudentByRoll(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null;
    }

    public List<Student> searchStudentsByName(String nameQuery) {
        List<Student> results = new ArrayList<>();
        String query = nameQuery.toLowerCase().trim();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(query)) {
                results.add(s);
            }
        }
        return results;
    }

    public boolean updateStudentMarks(int rollNumber, double[] newMarks) {
        Student s = findStudentByRoll(rollNumber);
        if (s == null) {
            return false;
        }
        s.setMarks(newMarks);
        recalculateRanks();
        return save();
    }

    public boolean deleteStudent(int rollNumber) {
        Student s = findStudentByRoll(rollNumber);
        if (s == null) {
            return false;
        }
        students.remove(s);
        recalculateRanks();
        return save();
    }

    public void recalculateRanks() {
        if (students.isEmpty()) return;

        // Sort copy by percentage descending
        List<Student> sortedList = new ArrayList<>(students);
        sortedList.sort((s1, s2) -> Double.compare(s2.getPercentage(), s1.getPercentage()));

        for (int i = 0; i < sortedList.size(); i++) {
            sortedList.get(i).setRank(i + 1);
        }
    }

    public boolean save() {
        return FileHandler.saveStudents(students, dataFilePath);
    }
}
