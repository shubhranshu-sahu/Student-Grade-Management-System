package util;

import model.Student;
import java.util.List;

public class ConsoleUI {
    // ANSI Color Escape Codes
    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";

    public static void printBanner() {
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║             STUDENT GRADE MANAGEMENT SYSTEM v1.0             ║" + RESET);
        System.out.println(CYAN + BOLD + "║             BoardInfinity Java Training Project              ║" + RESET);
        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════════════════════╝" + RESET);
    }

    public static void printMenu() {
        System.out.println();
        System.out.println(YELLOW + BOLD + "────────── MAIN MENU ──────────" + RESET);
        System.out.println(GREEN  + " 1. " + WHITE + "Add New Student");
        System.out.println(GREEN  + " 2. " + WHITE + "View All Students");
        System.out.println(GREEN  + " 3. " + WHITE + "View Student Performance Card");
        System.out.println(GREEN  + " 4. " + WHITE + "Search Student (by Roll No / Name)");
        System.out.println(GREEN  + " 5. " + WHITE + "Update Student Marks");
        System.out.println(GREEN  + " 6. " + WHITE + "Delete Student Record");
        System.out.println(GREEN  + " 7. " + WHITE + "View Class Rank List");
        System.out.println(GREEN  + " 8. " + WHITE + "View Summary & Statistics Report");
        System.out.println(GREEN  + " 9. " + WHITE + "Export Summary Report to File");
        System.out.println(RED    + "10. " + WHITE + "Exit Application");
        System.out.println(YELLOW + "───────────────────────────────" + RESET);
        System.out.print(BOLD + "Select an option (1-10): " + RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + BOLD + "✔ SUCCESS: " + RESET + GREEN + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + BOLD + "✖ ERROR: " + RESET + RED + message + RESET);
    }

    public static void printInfo(String message) {
        System.out.println(CYAN + BOLD + "ℹ INFO: " + RESET + CYAN + message + RESET);
    }

    public static void printTable(List<Student> students) {
        if (students.isEmpty()) {
            printInfo("No student records found.");
            return;
        }

        System.out.println();
        System.out.println(BOLD + "┌──────────┬──────────────────────────┬────────────┬──────────┬───────┬──────┐" + RESET);
        System.out.printf(BOLD + "│ %-8s │ %-24s │ %-10s │ %-8s │ %-5s │ %-4s │%n" + RESET,
                "Roll No", "Student Name", "Total Marks", "Percent", "Grade", "Rank");
        System.out.println(BOLD + "├──────────┼──────────────────────────┼────────────┼──────────┼───────┼──────┤" + RESET);

        for (Student s : students) {
            String gradeColor = getGradeColor(s.getGrade());
            System.out.printf("│ %-8d │ %-24s │ %6.1f/%-3d │ %6.2f%%  │ %s%-5s%s │ #%-3d │%n",
                    s.getRollNumber(),
                    truncate(s.getName(), 24),
                    s.getTotalMarks(),
                    Student.MAXIMUM_POSSIBLE_MARKS,
                    s.getPercentage(),
                    gradeColor, s.getGrade(), RESET,
                    s.getRank());
        }

        System.out.println(BOLD + "└──────────┴──────────────────────────┴────────────┴──────────┴───────┴──────┘" + RESET);
        System.out.println(CYAN + "Total Students: " + students.size() + RESET);
    }

    public static void printStudentCard(Student student) {
        if (student == null) {
            printError("Student not found.");
            return;
        }

        String gradeColor = getGradeColor(student.getGrade());
        System.out.println();
        System.out.println(PURPLE + BOLD + "╔════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(PURPLE + BOLD + "║                  STUDENT PERFORMANCE CARD                  ║" + RESET);
        System.out.println(PURPLE + BOLD + "╠════════════════════════════════════════════════════════════╣" + RESET);
        System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-15s : " + BOLD + "%-38s" + PURPLE + BOLD + " ║%n" + RESET, "Student Name", student.getName());
        System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-15s : %-38d" + PURPLE + BOLD + " ║%n" + RESET, "Roll Number", student.getRollNumber());
        System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-15s : #%-37d" + PURPLE + BOLD + " ║%n" + RESET, "Class Rank", student.getRank());
        System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-15s : %.2f / %d (%.2f%%)" + PURPLE + BOLD + "%-10s ║%n" + RESET,
                "Total Score", student.getTotalMarks(), Student.MAXIMUM_POSSIBLE_MARKS, student.getPercentage(), "");
        System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-15s : %s%-5s%s (%s)" + PURPLE + BOLD + "%-18s ║%n" + RESET,
                "Final Grade", gradeColor, student.getGrade(), RESET, Student.getGradeRemark(student.getGrade()), "");
        System.out.println(PURPLE + BOLD + "╠══════════════════════╤═════════╤═══════════════════════════╣" + RESET);
        System.out.printf(PURPLE + BOLD + "║ %-20s │ %-7s │ %-25s ║%n" + RESET, "Subject", "Marks", "Visual Score");
        System.out.println(PURPLE + BOLD + "╠══════════════════════╪═════════╪═══════════════════════════╣" + RESET);

        double[] marks = student.getMarks();
        for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
            String bar = getProgressBar(marks[i], Student.MAX_MARKS_PER_SUBJECT, 15);
            System.out.printf(PURPLE + BOLD + "║ " + RESET + "%-20s │ %5.1f/100 │ %-25s " + PURPLE + BOLD + "║%n" + RESET,
                    Student.SUBJECT_NAMES[i], marks[i], bar);
        }
        System.out.println(PURPLE + BOLD + "╚══════════════════════╧═════════╧═══════════════════════════╝" + RESET);
    }

    public static void printRankList(List<Student> students) {
        if (students.isEmpty()) {
            printInfo("No records available to generate rank list.");
            return;
        }

        System.out.println();
        System.out.println(YELLOW + BOLD + "🏆 🏆 🏆  CLASS RANK LIST  🏆 🏆 🏆" + RESET);
        System.out.println(BOLD + "┌──────┬──────────┬──────────────────────────┬──────────┬───────┐" + RESET);
        System.out.printf(BOLD + "│ %-4s │ %-8s │ %-24s │ %-8s │ %-5s │%n" + RESET, "Rank", "Roll No", "Student Name", "Percent", "Grade");
        System.out.println(BOLD + "├──────┼──────────┼──────────────────────────┼──────────┼───────┤" + RESET);

        for (Student s : students) {
            String badge = " ";
            if (s.getRank() == 1) badge = "🥇";
            else if (s.getRank() == 2) badge = "🥈";
            else if (s.getRank() == 3) badge = "🥉";

            String gradeColor = getGradeColor(s.getGrade());
            System.out.printf("│ #%-3d%s│ %-8d │ %-24s │ %6.2f%%  │ %s%-5s%s │%n",
                    s.getRank(), badge, s.getRollNumber(), truncate(s.getName(), 24),
                    s.getPercentage(), gradeColor, s.getGrade(), RESET);
        }

        System.out.println(BOLD + "└──────┴──────────┴──────────────────────────┴──────────┴───────┘" + RESET);
    }

    public static String getProgressBar(double current, double max, int totalBlocks) {
        double ratio = Math.min(1.0, Math.max(0.0, current / max));
        int filled = (int) Math.round(ratio * totalBlocks);
        StringBuilder sb = new StringBuilder();
        String color = GREEN;
        if (ratio < 0.4) color = RED;
        else if (ratio < 0.7) color = YELLOW;

        sb.append(color);
        for (int i = 0; i < filled; i++) sb.append("█");
        sb.append(RESET);
        for (int i = filled; i < totalBlocks; i++) sb.append("░");
        return sb.toString();
    }

    private static String getGradeColor(String grade) {
        switch (grade) {
            case "A+":
            case "A":  return GREEN + BOLD;
            case "B":
            case "C":  return YELLOW + BOLD;
            case "D":
            case "E":  return PURPLE + BOLD;
            default:   return RED + BOLD;
        }
    }

    private static String truncate(String text, int width) {
        if (text == null) return "";
        if (text.length() <= width) return text;
        return text.substring(0, width - 3) + "...";
    }
}
