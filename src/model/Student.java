package model;

import java.util.Arrays;

public class Student {
    public static final String[] SUBJECT_NAMES = {
        "Mathematics", "Science", "English", "Hindi", "Computer Science"
    };
    public static final int MAX_MARKS_PER_SUBJECT = 100;
    public static final int TOTAL_SUBJECTS = 5;
    public static final int MAXIMUM_POSSIBLE_MARKS = TOTAL_SUBJECTS * MAX_MARKS_PER_SUBJECT;

    private int rollNumber;
    private String name;
    private double[] marks; // 5 subjects
    private double totalMarks;
    private double percentage;
    private String grade;
    private int rank;

    public Student(int rollNumber, String name, double[] marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = Arrays.copyOf(marks, TOTAL_SUBJECTS);
        this.rank = 0;
        recalculate();
    }

    public void recalculate() {
        double sum = 0;
        for (double m : marks) {
            sum += m;
        }
        this.totalMarks = sum;
        this.percentage = (sum / MAXIMUM_POSSIBLE_MARKS) * 100.0;
        this.grade = computeGrade(this.percentage);
    }

    public static String computeGrade(double percentage) {
        if (percentage >= 90.0) return "A+";
        if (percentage >= 80.0) return "A";
        if (percentage >= 70.0) return "B";
        if (percentage >= 60.0) return "C";
        if (percentage >= 50.0) return "D";
        if (percentage >= 40.0) return "E";
        return "F";
    }

    public static String getGradeRemark(String grade) {
        switch (grade) {
            case "A+": return "Outstanding";
            case "A":  return "Excellent";
            case "B":  return "Very Good";
            case "C":  return "Good";
            case "D":  return "Average";
            case "E":  return "Below Average";
            default:   return "Fail";
        }
    }

    // Getters & Setters
    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double[] getMarks() { return marks; }
    public void setMarks(double[] marks) {
        this.marks = Arrays.copyOf(marks, TOTAL_SUBJECTS);
        recalculate();
    }

    public double getTotalMarks() { return totalMarks; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }

    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }

    // Serialization helper for text file storage (CSV format)
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(rollNumber).append(",").append(name);
        for (double mark : marks) {
            sb.append(",").append(mark);
        }
        return sb.toString();
    }

    // Deserialization helper from file line
    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 2 + TOTAL_SUBJECTS) {
            return null;
        }
        int rollNo = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        double[] marks = new double[TOTAL_SUBJECTS];
        for (int i = 0; i < TOTAL_SUBJECTS; i++) {
            marks[i] = Double.parseDouble(parts[2 + i].trim());
        }
        return new Student(rollNo, name, marks);
    }
}
