import java.util.Scanner;

public class StatisticalComputation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for number of inputs
        System.out.print("Enter how many numbers you want to input: ");
        int n = scanner.nextInt();

        // Check for valid count
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }

        // Initialize variables
        double sum = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;

        // Read numbers and compute sum, max, and min
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            double num = scanner.nextDouble();
            sum += num;

            if (num > max) max = num;
            if (num < min) min = num;
        }

        // Compute mean
        double mean = sum / n;

        // Display results
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
        System.out.println("Mean value: " + mean);

        scanner.close();
    }
}
