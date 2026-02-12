public class BinaryConverter {
    public static void main(String[] args) {
        String binaryString = "1101";

        // 1. Convert Binary (Base 2) to Decimal (Base 10)
        int decimal = Integer.parseInt(binaryString, 2);

        // 2. Convert Decimal (Base 10) to Octal (Base 8)
        String octal = Integer.toOctalString(decimal);

        System.out.println("Given Number: " + binaryString);
        System.out.println("Decimal Number: " + decimal);
        System.out.println("Octal: " + octal);
    }
}