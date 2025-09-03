import java.util.Scanner;

public class StringConcatDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter even number of strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        if (n % 2 != 0 || n == 0) {
            System.out.println("Please enter an even number greater than 0.");
            return;
        }

        String[] inputs = new String[n];

        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) {
            inputs[i] = sc.nextLine();
        }

        int half = n / 2;

        // First half -> String[]
        String[] strArray = new String[half];
        for (int i = 0; i < half; i++) {
            strArray[i] = inputs[i];
        }

        // Second half -> StringBuffer[]
        StringBuffer[] sbArray = new StringBuffer[half];
        for (int i = 0; i < half; i++) {
            sbArray[i] = new StringBuffer(inputs[half + i]);
        }

        // Resultant array of StringBuffer
        StringBuffer[] result = new StringBuffer[half * half];

        int index = 0;
        for (int i = 0; i < half; i++) {
            for (int j = 0; j < half; j++) {
                result[index] = new StringBuffer(strArray[i] + sbArray[j].toString());
                index++;
            }
        }

        // Display results
        System.out.println("\nConcatenated Results:");
        for (StringBuffer sb : result) {
            System.out.println(sb);
        }

        sc.close();
    }
}
