import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // ArrayIndexOutOfBoundsException
            int[] arr = { 10, 20, 30 };
            System.out.print("Enter array index to access (0-2): ");
            int idx = Integer.parseInt(sc.nextLine());
            System.out.println("Value at index " + idx + ": " + arr[idx]);

            // NumberFormatException
            System.out.print("Enter a number: ");
            int num = Integer.parseInt(sc.nextLine());
            System.out.println("You entered: " + num);

            // ArithmeticException
            System.out.print("Enter a number to divide 100 by: ");
            int divisor = Integer.parseInt(sc.nextLine());
            int result = 100 / divisor;
            System.out.println("100 / " + divisor + " = " + result);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index! " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format! " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error: Arithmetic exception! " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Some other exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed. Closing resources if any.");
            sc.close();
        }
    }
}