// //WAP having multiple catch and finally blocks where the catch blocks should handle the exceptions like,
// ArrayIndexOutOfBoundsException, NumberFormatException and ArithmeticException or any other exception. 

import java.util.Scanner;

public class MultiCatchFinallyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // ArrayIndexOutOfBoundsException
            int[] arr = { 10, 20, 30 };
            System.out.print("Enter index to access (0-2): ");
            int index = Integer.parseInt(sc.nextLine()); // may throw NumberFormatException
            System.out.println("Value at index " + index + ": " + arr[index]);

            // ArithmeticException
            System.out.print("Enter a number to divide 100: ");
            int divisor = Integer.parseInt(sc.nextLine());
            int result = 100 / divisor; // may throw ArithmeticException
            System.out.println("100 / " + divisor + " = " + result);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index accessed!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values!");

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");

        } catch (Exception e) {
            System.out.println("Some unexpected error occurred: " + e);

        } finally {
            System.out.println("Finally block executed: Program finished safely.");
            sc.close();
        }
    }
}
