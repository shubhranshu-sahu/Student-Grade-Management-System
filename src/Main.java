import manager.ReportGenerator;
import manager.StudentManager;
import model.Student;
import util.ConsoleUI;
import util.FileHandler;
import util.Validator;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String EXPORT_FILE_PATH = "data/report.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        ConsoleUI.printBanner();
        ConsoleUI.printInfo("Loaded " + manager.getAllStudents().size() + " student records from database file.");

        boolean running = true;

        while (running) {
            ConsoleUI.printMenu();
            String input = scanner.nextLine().trim();

            int choice = -1;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid choice! Please enter a number between 1 and 10.");
                continue;
            }

            switch (choice) {
                case 1:
                    handleAddStudent(scanner, manager);
                    break;
                case 2:
                    ConsoleUI.printTable(manager.getAllStudents());
                    break;
                case 3:
                    handleViewStudentCard(scanner, manager);
                    break;
                case 4:
                    handleSearchStudent(scanner, manager);
                    break;
                case 5:
                    handleUpdateMarks(scanner, manager);
                    break;
                case 6:
                    handleDeleteStudent(scanner, manager);
                    break;
                case 7:
                    ConsoleUI.printRankList(manager.getRankedStudents());
                    break;
                case 8:
                    ReportGenerator.displaySummaryReport(manager.getRankedStudents());
                    break;
                case 9:
                    handleExportReport(manager);
                    break;
                case 10:
                    running = false;
                    ConsoleUI.printSuccess("Data auto-saved. Thank you for using Student Grade Management System!");
                    break;
                default:
                    ConsoleUI.printError("Choice out of range! Please choose between 1 and 10.");
            }
        }

        scanner.close();
    }

    private static void handleAddStudent(Scanner scanner, StudentManager manager) {
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "=== ADD NEW STUDENT ===" + ConsoleUI.RESET);

        int rollNo = -1;
        while (true) {
            System.out.print("Enter Roll Number (e.g., 101): ");
            String str = scanner.nextLine().trim();
            try {
                rollNo = Integer.parseInt(str);
                if (!Validator.isValidRollNumber(rollNo)) {
                    ConsoleUI.printError("Roll number must be a positive integer!");
                    continue;
                }
                if (Validator.isDuplicateRollNumber(rollNo, manager.getAllStudents())) {
                    ConsoleUI.printError("Roll number " + rollNo + " already exists! Duplicate roll numbers are not allowed.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid input! Roll number must be a valid integer.");
            }
        }

        String name = "";
        while (true) {
            System.out.print("Enter Student Full Name: ");
            name = scanner.nextLine().trim();
            if (!Validator.isValidName(name)) {
                ConsoleUI.printError("Invalid name! Name must contain letters and spaces only.");
                continue;
            }
            break;
        }

        double[] marks = new double[Student.TOTAL_SUBJECTS];
        System.out.println(ConsoleUI.CYAN + "Enter marks out of 100 for the following 5 subjects:" + ConsoleUI.RESET);

        for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
            while (true) {
                System.out.printf("  Marks for %s: ", Student.SUBJECT_NAMES[i]);
                String str = scanner.nextLine().trim();
                try {
                    double m = Double.parseDouble(str);
                    if (!Validator.isValidMarks(m)) {
                        ConsoleUI.printError("Marks must be between 0 and 100!");
                        continue;
                    }
                    marks[i] = m;
                    break;
                } catch (NumberFormatException e) {
                    ConsoleUI.printError("Invalid input! Please enter a valid decimal number.");
                }
            }
        }

        Student student = new Student(rollNo, name, marks);
        if (manager.addStudent(student)) {
            ConsoleUI.printSuccess("Student '" + name + "' (Roll #" + rollNo + ") added successfully!");
        } else {
            ConsoleUI.printError("Failed to save student record to disk.");
        }
    }

    private static void handleViewStudentCard(Scanner scanner, StudentManager manager) {
        System.out.println();
        System.out.print("Enter Roll Number to view card: ");
        String str = scanner.nextLine().trim();
        try {
            int rollNo = Integer.parseInt(str);
            Student student = manager.findStudentByRoll(rollNo);
            if (student != null) {
                ConsoleUI.printStudentCard(student);
            } else {
                ConsoleUI.printError("Student with Roll Number " + rollNo + " not found.");
            }
        } catch (NumberFormatException e) {
            ConsoleUI.printError("Invalid Roll Number entered!");
        }
    }

    private static void handleSearchStudent(Scanner scanner, StudentManager manager) {
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "=== SEARCH STUDENT ===" + ConsoleUI.RESET);
        System.out.println("1. Search by Roll Number");
        System.out.println("2. Search by Name");
        System.out.print("Choose search method (1-2): ");

        String choiceStr = scanner.nextLine().trim();
        if (choiceStr.equals("1")) {
            System.out.print("Enter Roll Number: ");
            try {
                int rollNo = Integer.parseInt(scanner.nextLine().trim());
                Student s = manager.findStudentByRoll(rollNo);
                if (s != null) {
                    ConsoleUI.printStudentCard(s);
                } else {
                    ConsoleUI.printError("No student found with Roll Number " + rollNo);
                }
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid Roll Number!");
            }
        } else if (choiceStr.equals("2")) {
            System.out.print("Enter Name (or partial name): ");
            String query = scanner.nextLine().trim();
            List<Student> results = manager.searchStudentsByName(query);
            if (results.isEmpty()) {
                ConsoleUI.printError("No student found matching query: '" + query + "'");
            } else {
                ConsoleUI.printInfo("Found " + results.size() + " matching student(s):");
                ConsoleUI.printTable(results);
            }
        } else {
            ConsoleUI.printError("Invalid choice!");
        }
    }

    private static void handleUpdateMarks(Scanner scanner, StudentManager manager) {
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "=== UPDATE MARKS ===" + ConsoleUI.RESET);
        System.out.print("Enter Roll Number of student to update: ");

        int rollNo = -1;
        try {
            rollNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            ConsoleUI.printError("Invalid Roll Number!");
            return;
        }

        Student student = manager.findStudentByRoll(rollNo);
        if (student == null) {
            ConsoleUI.printError("Student with Roll Number " + rollNo + " not found!");
            return;
        }

        ConsoleUI.printInfo("Updating marks for student: " + student.getName() + " (Roll #" + rollNo + ")");
        double[] newMarks = new double[Student.TOTAL_SUBJECTS];

        for (int i = 0; i < Student.TOTAL_SUBJECTS; i++) {
            while (true) {
                System.out.printf("  Current %s: %.1f | Enter new marks (or press Enter to keep current): ",
                        Student.SUBJECT_NAMES[i], student.getMarks()[i]);
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    newMarks[i] = student.getMarks()[i];
                    break;
                }
                try {
                    double val = Double.parseDouble(line);
                    if (!Validator.isValidMarks(val)) {
                        ConsoleUI.printError("Marks must be between 0 and 100!");
                        continue;
                    }
                    newMarks[i] = val;
                    break;
                } catch (NumberFormatException e) {
                    ConsoleUI.printError("Invalid decimal number entered!");
                }
            }
        }

        if (manager.updateStudentMarks(rollNo, newMarks)) {
            ConsoleUI.printSuccess("Marks updated successfully! Recalculated total, grade, and rank.");
            ConsoleUI.printStudentCard(manager.findStudentByRoll(rollNo));
        } else {
            ConsoleUI.printError("Failed to update student marks.");
        }
    }

    private static void handleDeleteStudent(Scanner scanner, StudentManager manager) {
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "=== DELETE STUDENT ===" + ConsoleUI.RESET);
        System.out.print("Enter Roll Number to delete: ");

        int rollNo = -1;
        try {
            rollNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            ConsoleUI.printError("Invalid Roll Number!");
            return;
        }

        Student student = manager.findStudentByRoll(rollNo);
        if (student == null) {
            ConsoleUI.printError("Student with Roll Number " + rollNo + " not found!");
            return;
        }

        System.out.print(ConsoleUI.RED + ConsoleUI.BOLD + "Are you sure you want to delete student '"
                + student.getName() + "' (Roll #" + rollNo + ")? (y/N): " + ConsoleUI.RESET);
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            if (manager.deleteStudent(rollNo)) {
                ConsoleUI.printSuccess("Student record deleted successfully.");
            } else {
                ConsoleUI.printError("Failed to delete student record.");
            }
        } else {
            ConsoleUI.printInfo("Delete operation cancelled.");
        }
    }

    private static void handleExportReport(StudentManager manager) {
        String reportText = ReportGenerator.generateExportableReport(manager.getRankedStudents());
        if (FileHandler.exportReport(reportText, EXPORT_FILE_PATH)) {
            ConsoleUI.printSuccess("Summary report exported successfully to file: " + EXPORT_FILE_PATH);
        } else {
            ConsoleUI.printError("Failed to export summary report.");
        }
    }
}
