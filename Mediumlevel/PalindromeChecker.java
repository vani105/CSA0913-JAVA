import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Case 1: String Palindrome");
        System.out.println("Case 2: Number Palindrome");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter the String: ");
                String str = sc.next();
                if (isPalindrome(str)) {
                    System.out.println("Palindrome");
                } else {
                    System.out.println("Not a Palindrome");
                }
                break;

            case 2:
                System.out.print("Enter the Number: ");
                String num = sc.next(); // Read as string to handle decimals and large numbers
                if (isPalindrome(num)) {
                    System.out.println("Palindrome");
                } else {
                    System.out.println("Not a Palindrome");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }

    // Logic to check palindrome
    public static boolean isPalindrome(String text) {
        String cleanText = text.toUpperCase(); // Normalize for case-sensitivity
        String reversed = new StringBuilder(cleanText).reverse().toString();
        return cleanText.equals(reversed);
    }
}