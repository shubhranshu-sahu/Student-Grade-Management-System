package manager;

import model.Student;
import util.ConsoleUI;

import java.util.*;

public class ReportGenerator {

    public static void displaySummaryReport(List<Student> students) {
        if (students.isEmpty()) {
            ConsoleUI.printInfo("No student data available for analytics.");
            return;
        }

        double totalPercent = 0;
        Student highestScorer = students.get(0);
        Student lowestScorer = students.get(0);

        double[] subjectSums = new double[Student.TOTAL_SUBJECTS];
        Map<String, Integer> gradeCounts = new LinkedHashMap<>();
        gradeCounts.put("A+", 0);
        gradeCounts.put("A",  0);
        gradeCounts.put("B",  0);
        gradeCounts.put("C",  0);
        gradeCounts.put("D",  0);
        gradeCounts.put("E",  0);
        gradeCounts.put("F",  0);

        for (Student s : students) {
            totalPercent += s.getPercentage();

            if (s.getPercentage() > highestScorer.getPercentage()) {
                highestScorer = s;
            }
            if (s.getPercentage() < lowestScorer.getPercentage()) {
                lowestScorer = s;
            }

            double[] marks = s.getMarks();
            for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
                subjectSums[i] += marks[i];
            }

            String grade = s.getGrade();
            gradeCounts.put(grade, gradeCounts.getOrDefault(grade, 0) + 1);
        }

        double classAveragePercent = totalPercent / students.size();

        System.out.println();
        System.out.println(ConsoleUI.CYAN + ConsoleUI.BOLD + "════════════════════════ CLASS ANALYTICS & SUMMARY ════════════════════════" + ConsoleUI.RESET);
        System.out.printf("  %-25s : %d%n", "Total Students Enrolled", students.size());
        System.out.printf("  %-25s : %.2f%%%n", "Overall Class Average", classAveragePercent);
        System.out.printf("  %-25s : %s (Roll #%d) - %.2f%% [Grade %s]%n",
                "Highest Performing Student", highestScorer.getName(), highestScorer.getRollNumber(),
                highestScorer.getPercentage(), highestScorer.getGrade());
        System.out.printf("  %-25s : %s (Roll #%d) - %.2f%% [Grade %s]%n",
                "Lowest Performing Student", lowestScorer.getName(), lowestScorer.getRollNumber(),
                lowestScorer.getPercentage(), lowestScorer.getGrade());

        System.out.println();
        System.out.println(ConsoleUI.YELLOW + ConsoleUI.BOLD + "── SUBJECT-WISE AVERAGE MARKS (Out of 100) ──" + ConsoleUI.RESET);
        for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
            double avg = subjectSums[i] / students.size();
            String bar = ConsoleUI.getProgressBar(avg, 100, 20);
            System.out.printf("  %-20s : %6.2f  %s%n", Student.SUBJECT_NAMES[i], avg, bar);
        }

        System.out.println();
        System.out.println(ConsoleUI.PURPLE + ConsoleUI.BOLD + "── GRADE DISTRIBUTION ──" + ConsoleUI.RESET);
        for (Map.Entry<String, Integer> entry : gradeCounts.entrySet()) {
            String g = entry.getKey();
            int count = entry.getValue();
            StringBuilder bar = new StringBuilder();
            for (int k = 0; k < count; k++) bar.append("█");
            System.out.printf("  Grade %-2s : %s %d student(s)%n", g, bar.toString(), count);
        }
        System.out.println(ConsoleUI.CYAN + ConsoleUI.BOLD + "═══════════════════════════════════════════════════════════════════════════" + ConsoleUI.RESET);
    }

    public static String generateExportableReport(List<Student> students) {
        StringBuilder sb = new StringBuilder();
        sb.append("===============================================================\n");
        sb.append("         STUDENT GRADE MANAGEMENT SYSTEM - SUMMARY REPORT       \n");
        sb.append("===============================================================\n\n");

        if (students.isEmpty()) {
            sb.append("No student records available.\n");
            return sb.toString();
        }

        double totalPercent = 0;
        Student highestScorer = students.get(0);
        Student lowestScorer = students.get(0);
        double[] subjectSums = new double[Student.TOTAL_SUBJECTS];
        Map<String, Integer> gradeCounts = new LinkedHashMap<>();

        for (Student s : students) {
            totalPercent += s.getPercentage();
            if (s.getPercentage() > highestScorer.getPercentage()) highestScorer = s;
            if (s.getPercentage() < lowestScorer.getPercentage()) lowestScorer = s;

            double[] marks = s.getMarks();
            for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
                subjectSums[i] += marks[i];
            }
            String g = s.getGrade();
            gradeCounts.put(g, gradeCounts.getOrDefault(g, 0) + 1);
        }

        double classAvg = totalPercent / students.size();

        sb.append(String.format("Total Students        : %d\n", students.size()));
        sb.append(String.format("Class Average         : %.2f%%\n", classAvg));
        sb.append(String.format("Top Performer         : %s (Roll #%d) - %.2f%% [%s]\n",
                highestScorer.getName(), highestScorer.getRollNumber(), highestScorer.getPercentage(), highestScorer.getGrade()));
        sb.append(String.format("Lowest Performer      : %s (Roll #%d) - %.2f%% [%s]\n\n",
                lowestScorer.getName(), lowestScorer.getRollNumber(), lowestScorer.getPercentage(), lowestScorer.getGrade()));

        sb.append("---------------------------------------------------------------\n");
        sb.append("SUBJECT-WISE AVERAGES:\n");
        sb.append("---------------------------------------------------------------\n");
        for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
            sb.append(String.format("  %-20s : %.2f / 100\n", Student.SUBJECT_NAMES[i], subjectSums[i] / students.size()));
        }

        sb.append("\n---------------------------------------------------------------\n");
        sb.append("GRADE DISTRIBUTION:\n");
        sb.append("---------------------------------------------------------------\n");
        for (Map.Entry<String, Integer> entry : gradeCounts.entrySet()) {
            sb.append(String.format("  Grade %-2s : %d student(s)\n", entry.getKey(), entry.getValue()));
        }

        sb.append("\n---------------------------------------------------------------\n");
        sb.append("STUDENT ROSTER & RANKS:\n");
        sb.append("---------------------------------------------------------------\n");
        sb.append(String.format("%-6s | %-8s | %-24s | %-8s | %-5s\n", "Rank", "Roll No", "Name", "Percent", "Grade"));
        sb.append("---------------------------------------------------------------\n");

        for (Student s : students) {
            sb.append(String.format("#%-5d | %-8d | %-24s | %6.2f%%  | %-5s\n",
                    s.getRank(), s.getRollNumber(), s.getName(), s.getPercentage(), s.getGrade()));
        }
        sb.append("===============================================================\n");

        return sb.toString();
    }
}
