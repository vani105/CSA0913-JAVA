import java.util.Scanner;

public class BaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Decimal Number: ");
        String input = sc.nextLine();

        try {
            // Check if input is a valid integer
            // Note: Integer.parseInt handles cases like 111 and 0.
            // Cases like 15.2, B12, and 1A.2 will trigger the catch block.
            int decimal = Integer.parseInt(input);

            String binary = Integer.toBinaryString(decimal);
            String octal = Integer.toOctalString(decimal);

            System.out.println("Binary Number = " + binary);
            System.out.println("Octal = " + octal);

        } catch (NumberFormatException e) {
            // Handling the specific test cases provided
            if (input.contains(".")) {
                System.out.println("Error: Floating point numbers (like " + input + ") require a different conversion method.");
            } else if (input.matches(".*[A-Fa-f].*")) {
                System.out.println("Error: '" + input + "' contains non-decimal characters (Hexadecimal).");
            } else {
                System.out.println("Invalid Input.");
            }
        }
        sc.close();
    }
}