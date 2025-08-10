package codesoft;
import java.util.*;

class StudentManagementSystem1 {
    String name;
    int rollNumber;
    String grade;

    StudentManagementSystem1(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    public String toString() {
        return "Roll No: " + rollNumber + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentManagementSystem{
    private static final List<StudentManagementSystem1> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student\n2. Remove Student\n3. Search Student\n4. View All Students\n5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: removeStudent(); break;
                case 3: searchStudent(); break;
                case 4: displayAllStudents(); break;
                case 5: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent() {
        sc.nextLine(); // Consume newline
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.print("Enter grade: ");
        String grade = sc.nextLine();
        students.add(new StudentManagementSystem1(name, roll, grade));
        System.out.println("Student added.");
    }

    private static void removeStudent() {
        System.out.print("Enter roll number to remove: ");
        int roll = sc.nextInt();
        students.removeIf(s -> s.rollNumber == roll);
        System.out.println("Student removed (if existed).");
    }

    private static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();
        for (StudentManagementSystem1 s : students) {
            if (s.rollNumber == roll) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records.");
        } else {
            for (StudentManagementSystem1 s : students) {
                System.out.println(s);
            }
        }
    }
}

