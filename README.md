# 🎓 Student Grade Management System (Java CLI)

A feature-rich, object-oriented Command Line Interface (CLI) application built in Java for managing student academic records across multiple subjects. Developed as part of the Java Training Program by Board Infinity.

---

## 🌟 Key Features

- **Full CRUD Operations**: Add, View, Search, Update, and Delete student records.
- **Multi-Subject Support**: Tracks 5 core subjects (Mathematics, Science, English, Hindi, Computer Science).
- **Automated Grade & Rank Calculations**: Computes total marks, percentage, letter grades (A+ to F), and class ranks dynamically.
- **Rich ANSI Console UI**: Includes ASCII titles, clean Unicode tables, colored alerts, and visual bar charts.
- **Student Performance Cards**: Detailed single-student card view with subject-wise progress bars.
- **Class Summary & Rank List**: Displays toppers (🥇🥈🥉), class average, subject-wise averages, and grade distributions.
- **Data Persistence**: Automatically loads and saves student records to `data/students.txt`.
- **Export Functionality**: Export complete class summary reports to `data/report.txt`.

---

## 🖼️ Screenshots & Demo

### 1. Main Menu & Formatted Student Roster
![Main Menu & Student Table](screenshots/main_menu_and_table.png)

### 2. Class Analytics, Subject Averages & Grade Distribution
![Class Analytics & Summary Report](screenshots/analytics_and_summary.png)

---

## 📁 Project Structure

```
Student-Grade-Management-System/
├── src/
│   ├── model/
│   │   └── Student.java          # Student entity & mark computation logic
│   ├── manager/
│   │   ├── StudentManager.java   # Core CRUD management & ArrayList storage
│   │   └── ReportGenerator.java  # Analytics, toppers, averages & grade distributions
│   ├── util/
│   │   ├── FileHandler.java      # Data persistence (saving/loading files)
│   │   ├── Validator.java        # Input validation helpers
│   │   └── ConsoleUI.java        # ANSI colors, tables, visual cards & ASCII art
│   └── Main.java                 # Entry point & interactive CLI menu
├── data/
│   ├── students.txt              # Persisted student data file
│   └── report.txt                # Exported analytical reports
├── screenshots/
│   ├── main_menu_and_table.png   # Main menu & formatted student roster table
│   └── analytics_and_summary.png # Class analytics & grade distribution
├── .gitignore
└── README.md
```

---

## 🚀 How to Run

### Prerequisites
- **Java Development Kit (JDK 8 or higher)** installed and configured in your system `PATH`.

### Steps

1. **Clone the repository:**
   ```bash
   git clone https://github.com/shubhranshu-sahu/Student-Grade-Management-System.git
   cd Student-Grade-Management-System
   ```

2. **Compile the source code:**
   ```bash
   javac -d out src/model/*.java src/manager/*.java src/util/*.java src/Main.java
   ```

3. **Run the application:**
   ```bash
   java -cp out Main
   ```

---

## 📊 Subjects Included

1. Mathematics (100)
2. Science (100)
3. English (100)
4. Hindi (100)
5. Computer Science (100)

**Total Marks:** 500

---

## 📜 Grading Scheme

| Percentage Range | Grade | Description |
| ---------------- | ----- | ----------- |
| 90% – 100%       | **A+** | Outstanding |
| 80% – 89.9%      | **A**  | Excellent   |
| 70% – 79.9%      | **B**  | Very Good   |
| 60% – 69.9%      | **C**  | Good        |
| 50% – 59.9%      | **D**  | Average     |
| 40% – 49.9%      | **E**  | Below Avg   |
| Below 40%        | **F**  | Fail        |

---

## 🛠️ Java Concepts Demonstrated

- **Object-Oriented Programming (OOP)**: Encapsulation, abstraction, separation of concerns.
- **Collections Framework**: `ArrayList`, `Collections.sort`, custom `Comparator`.
- **File I/O**: `BufferedReader`, `BufferedWriter`, `File` operations.
- **Modular Package Structure**: `model`, `manager`, `util`.
- **Input Validation & Exception Handling**.
- **Formatted Strings & ANSI Styling**.

---

## 👨‍💻 Author
Developed for Java Training Project Submission.
