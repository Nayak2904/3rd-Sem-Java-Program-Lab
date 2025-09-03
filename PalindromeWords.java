import java.util.Scanner;

public class PalindromeWords {
    // Method to check palindrome
    public static boolean isPalindrome(String word) {
        int left = 0, right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input sentence
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Split into words
        String[] words = input.split("\\s+");

        System.out.println("\nPalindrome words in the string:");
        boolean found = false;
        for (String word : words) {
            if (word.length() > 1 && isPalindrome(word)) { // single letters excluded
                System.out.println(word);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No palindrome words found.");
        }

        sc.close();
    }
}
