import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class StudentGradeTracker {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Student class
    static class Student {
        String name;
        int rollNumber;
        double marks;

        Student(String name, int rollNumber, double marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks;
        }

        String getGrade() {
            if (marks >= 90) return "A+";
            else if (marks >= 80) return "A";
            else if (marks >= 70) return "B";
            else if (marks >= 60) return "C";
            else if (marks >= 50) return "D";
            else return "F";
        }
    }

    // Add student
    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        int roll = readInt("Enter roll number: ", 1, 999999);

        if (findStudentIndex(roll) != -1) {
            System.out.println("Roll number already exists!");
            return;
        }

        double marks = readMarks("Enter marks (0-100): ");

        students.add(new Student(name, roll, marks));

        System.out.println("Student added successfully!");
    }

    // Display all students
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== STUDENT RECORDS ==========");

        System.out.printf("%-20s %-12s %-12s %-10s%n",
                "Name", "Roll No.", "Marks", "Grade");

        System.out.println("-----------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %-12d %-12.2f %-10s%n",
                    s.name, s.rollNumber, s.marks, s.getGrade());
        }
    }

    // Search student
    static void searchStudent() {
        int roll = readInt("Enter roll number to search: ", 1, 999999);

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            Student s = students.get(index);

            System.out.println("\nStudent Found!");
            System.out.println("Name: " + s.name);
            System.out.println("Roll Number: " + s.rollNumber);
            System.out.println("Marks: " + s.marks);
            System.out.println("Grade: " + s.getGrade());
        }
    }

    // Update marks
    static void updateStudent() {
        int roll = readInt("Enter roll number: ", 1, 999999);

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        Student s = students.get(index);

        System.out.println("Current marks: " + s.marks);

        s.marks = readMarks("Enter new marks (0-100): ");

        System.out.println("Marks updated successfully!");
    }

    // Delete student
    static void deleteStudent() {
        int roll = readInt("Enter roll number to delete: ", 1, 999999);

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            students.remove(index);
            System.out.println("Student deleted successfully!");
        }
    }

    // Generate summary report
    static void generateReport() {
        if (students.isEmpty()) {
            System.out.println("No records available for report.");
            return;
        }

        double total = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;

        Student topStudent = students.get(0);
        Student lowestStudent = students.get(0);

        for (Student s : students) {
            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topStudent = s;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s;
            }
        }

        double average = total / students.size();

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.println("Total Students: " + students.size());

        System.out.printf(Locale.US,
                "Average Marks: %.2f%n", average);

        System.out.printf(Locale.US,
                "Highest Marks: %.2f%n", highest);

        System.out.println("Top Student: " + topStudent.name);

        System.out.printf(Locale.US,
                "Lowest Marks: %.2f%n", lowest);

        System.out.println("Lowest Scoring Student: "
                + lowestStudent.name);

        System.out.println("====================================");
    }

    // Find student by roll number
    static int findStudentIndex(int roll) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).rollNumber == roll) {
                return i;
            }
        }
        return -1;
    }

    // Validate integer input
    static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(input.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println("Enter a number between "
                        + min + " and " + max);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a whole number.");
            }
        }
    }

    // Validate marks
    static double readMarks(String message) {
        while (true) {
            System.out.print(message);

            try {
                double marks = Double.parseDouble(input.nextLine().trim());

                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric marks.");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==================================");
            System.out.println("       STUDENT GRADE TRACKER");
            System.out.println("==================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Generate Summary Report");
            System.out.println("7. Exit");
            System.out.println("==================================");

            int choice = readInt("Enter your choice: ", 1, 7);

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    generateReport();
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    input.close();
                    return;
            }
        }
    }
}