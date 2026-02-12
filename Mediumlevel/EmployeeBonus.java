import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input gathering
        System.out.print("Enter the grade of the employee: ");
        char grade = sc.next().toUpperCase().charAt(0);
        
        System.out.print("Enter the employee salary: ");
        double salary = sc.nextDouble();

        double bonusPercentage = 0;

        // 1. Assign base bonus based on grade
        if (grade == 'A') {
            bonusPercentage = 0.05; // 5%
        } else if (grade == 'B') {
            bonusPercentage = 0.10; // 10%
        } else {
            System.out.println("Invalid Grade entered.");
            return;
        }

        // 2. Add extra 2% bonus if salary is less than 10,000
        if (salary < 10000) {
            bonusPercentage += 0.02; // Extra 2%
        }

        // 3. Final calculations
        double bonusAmount = salary * bonusPercentage;
        double totalSalary = salary + bonusAmount;

        // Output results
        System.out.println("Salary=" + (int)salary);
        System.out.println("Bonus=" + bonusAmount);
        System.out.println("Total to be paid:" + totalSalary);
        
        sc.close();
    }
}