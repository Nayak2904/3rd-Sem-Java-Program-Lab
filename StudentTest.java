import java.util.Scanner;
import java.util.Arrays;

class Student {
    private static int nextRollNo = 1; // static variable to assign roll numbers
    private int rollNo;
    private String name;
    private double percentage;

    // Constructor
    Student(String name, double percentage) {
        this.rollNo = assignRollNo(); // assign roll number using static method
        this.name = name;
        this.percentage = percentage;
    }

    // Static method to assign roll number
    private static int assignRollNo() {
        return nextRollNo++;
    }

    // Getter methods
    public double getPercentage() {
        return percentage;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Percentage: " + percentage + "%");
    }

    // Static method to sort students by percentage
    public static void sortStudent(Student[] students) {
        Arrays.sort(students, (s1, s2) -> Double.compare(s1.getPercentage(), s2.getPercentage()));
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        Student[] students = new Student[n];

        // Input details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for student " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Percentage: ");
            double percentage = sc.nextDouble();
            sc.nextLine(); // Consume newline

            students[i] = new Student(name, percentage);
        }

        // Sort students by percentage
        Student.sortStudent(students);

        // Display sorted students
        System.out.println("\nStudents sorted by percentage (ascending):");
        for (Student s : students) {
            s.display();
        }

        sc.close();
    }
}
