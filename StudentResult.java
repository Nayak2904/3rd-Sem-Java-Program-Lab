import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input basic details
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll No: ");
            int rollNo = Integer.parseInt(sc.nextLine()); // May throw NumberFormatException

            System.out.print("Enter number of subjects: ");
            int subjects = Integer.parseInt(sc.nextLine());

            int total = 0;

            // Enter marks
            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks of subject " + i + ": ");
                int marks = Integer.parseInt(sc.nextLine()); // May throw NumberFormatException

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks entered for subject " + i + ". Must be between 0 and 100.");
                    return;
                }
                total += marks;
            }

            double percentage = (double) total / subjects;

            // Grade assignment
            char grade;
            if (percentage >= 90)
                grade = 'A';
            else if (percentage >= 75)
                grade = 'B';
            else if (percentage >= 50)
                grade = 'C';
            else
                grade = 'D';

            // Output
            System.out.println("\n----- Student Report -----");
            System.out.println("Name       : " + name);
            System.out.println("Roll No.   : " + rollNo);
            System.out.println("Subjects   : " + subjects);
            System.out.println("Total Marks: " + total);
            System.out.println("Percentage : " + percentage + "%");
            System.out.println("Grade      : " + grade);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values for Roll No and Marks!");
        }

        sc.close();
    }
}
