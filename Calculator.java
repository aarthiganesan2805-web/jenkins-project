import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double num1, num2, result;

        do {

            System.out.println("\n===== SIMPLE CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    result = num1 + num2;

                    System.out.println("Result = " + result);

                    CalculationDataAccess.saveCalculation("Addition", num1, num2, result);

                    break;

                case 2:

                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    result = num1 - num2;

                    System.out.println("Result = " + result);

                    CalculationDataAccess.saveCalculation("Subtraction", num1, num2, result);

                    break;

                case 3:

                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    result = num1 * num2;

                    System.out.println("Result = " + result);

                    CalculationDataAccess.saveCalculation("Multiplication", num1, num2, result);

                    break;

                case 4:

                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    if (num2 == 0) {

                        System.out.println("Error: Cannot divide by zero.");

                    } else {

                        result = num1 / num2;

                        System.out.println("Result = " + result);

                        CalculationDataAccess.saveCalculation("Division", num1, num2, result);

                    }

                    break;

                case 5:

                    System.out.println("Thank you for using the Calculator!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 5);

        sc.close();
    }
}