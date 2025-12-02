import java.util.Scanner;

// 1. Student Class
class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }
}

// 2. GradeCalculator Class
class GradeCalculator {
    public String calculateGrade(double marks) {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "D";
        }
    }
}

// 3. MainApp Class
public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // i. Accept user input to create a Student object
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student marks: ");
        double marks = scanner.nextDouble();

        // Create Student object
        Student student = new Student(name, marks);

        // Create GradeCalculator object
        GradeCalculator gradeCalculator = new GradeCalculator();

        // ii. Use GradeCalculator to compute the grade
        String grade = gradeCalculator.calculateGrade(student.getMarks());

        // iii. Display student details along with calculated grade
        System.out.println("\n=== Student Report ===");
        student.displayDetails();
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}