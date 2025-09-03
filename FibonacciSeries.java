// import java.util.Scanner;

// public class FibonacciSeries {
//     public static void main(String[] args) {
//         // Create Scanner object to read input from user
//         Scanner scanner = new Scanner(System.in);

//         // Prompt user for the upper limit
//         System.out.print("Enter a number to print Fibonacci series up to: ");
//         int limit = scanner.nextInt();

//         // Initialize first two terms
//         int a = 0, b = 1;

//         System.out.println("Fibonacci series up to " + limit + ":");

//         // Print Fibonacci numbers up to the limit
//         while (a <= limit) {
//             System.out.print(a + " ");
//             int next = a + b;
//             a = b;
//             b = next;
//         }

//         // Close scanner
//         scanner.close();
//     }
// }


import java.util.Scanner;

public class FibonacciSeries {
     public static void printFibonacci(int n) {
        int a = 0, b = 1;
        while (a <= n) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    
        System.out.println();   

    }
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to print Fibonacci series up to: ");
        int n = scanner.nextInt();
        System.out.println("Fibonacci series up to " + n + ":");
        printFibonacci(n);
        scanner.close();

    }
   


}
