import java.util.*;

public class RemoveCommonChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two strings
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Convert to StringBuilder (mutable)
        StringBuilder sb1 = new StringBuilder(str1);
        StringBuilder sb2 = new StringBuilder(str2);

        // Use a set to store common characters
        Set<Character> commonChars = new HashSet<>();

        for (char c : str1.toCharArray()) {
            if (str2.indexOf(c) != -1) {
                commonChars.add(c);
            }
        }

        // Remove common characters from first string
        for (char c : commonChars) {
            int index;
            while ((index = sb1.indexOf(String.valueOf(c))) != -1) {
                sb1.deleteCharAt(index);
            }
        }

        // Remove common characters from second string
        for (char c : commonChars) {
            int index;
            while ((index = sb2.indexOf(String.valueOf(c))) != -1) {
                sb2.deleteCharAt(index);
            }
        }

        // Output
        System.out.println("\nAfter removing common characters:");
        System.out.println("First String  : " + sb1.toString());
        System.out.println("Second String : " + sb2.toString());

        sc.close();
    }
}
