import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;
    char grade;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private char calculateGrade(int marks) {
        if (marks >= 90) return 'A';
        else if (marks >= 80) return 'B';
        else if (marks >= 70) return 'C';
        else if (marks >= 60) return 'D';
        else return 'F';
    }

    public void display() {
        System.out.println("Name: " + name + " | Marks: " + marks + " | Grade: " + grade);
    }
}

public class GradeManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n=== Student Grade Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter marks (0-100): ");
                    int marks = scanner.nextInt();
                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks. Please enter between 0 and 100.");
                        break;
                    }
                    studentList.add(new Student(name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Student List ---");
                    if (studentList.isEmpty()) {
                        System.out.println("No students to display.");
                    } else {
                        for (Student s : studentList) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        } while (choice != 3);

        scanner.close();
    }
}
