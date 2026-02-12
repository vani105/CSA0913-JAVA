public class Factorial {
    public static void main(String[] args) {
        int n = 6;
        System.out.println("The factorial of " + n + " is: " + fact(n));
    }

    static long fact(int n) {
        if (n <= 1) return 1;
        return n * fact(n - 1);
    }
    
}
