import java.util.Scanner;

public class StudentGradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks for four subjects
        System.out.print("Enter the marks in python: ");
        double python = sc.nextDouble();
        
        System.out.print("Enter the marks in c programming: ");
        double cProg = sc.nextDouble();
        
        System.out.print("Enter the marks in Mathematics: ");
        double maths = sc.nextDouble();
        
        System.out.print("Enter the marks in Physics: ");
        double physics = sc.nextDouble();

        // Calculations
        double total = python + cProg + maths + physics;
        double aggregate = total / 4.0;

        System.out.println("Total= " + (int)total);
        System.out.println("Aggregate = " + aggregate);

        // Grading Logic
        if (aggregate > 75) {
            System.out.println("DISTINCTION");
        } else if (aggregate >= 60 && aggregate < 75) {
            System.out.println("FIRST DIVISION");
        } else if (aggregate >= 50 && aggregate < 60) {
            System.out.println("SECOND DIVISION");
        } else if (aggregate >= 40 && aggregate < 50) {
            System.out.println("THIRD DIVISION");
        } else {
            System.out.println("FAIL");
        }
        
        sc.close();
    }
}