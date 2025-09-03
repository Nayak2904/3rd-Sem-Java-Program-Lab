import java.util.Scanner;

public class StudentGradeCLI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll number: ");
            String rollNo = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int subjects = Integer.parseInt(sc.nextLine());

            double total = 0;
            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                String markStr = sc.nextLine();
                double mark = Double.parseDouble(markStr);
                if (mark < 0 || mark > 100) {
                    throw new NumberFormatException("Marks should be between 0 and 100.");
                }
                total += mark;
            }

            double percentage = total / subjects;
            char grade;
            if (percentage >= 90)
                grade = 'A';
            else if (percentage >= 75)
                grade = 'B';
            else if (percentage >= 60)
                grade = 'C';
            else if (percentage >= 50)
                grade = 'D';
            else
                grade = 'F';

            System.out.println("\nName: " + name);
            System.out.println("Roll No: " + rollNo);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}