
import java.util.Scanner;
import java.util.InputMismatchException;

public class SimpleCalculator {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        float num1 = 0;
        float num2 = 0;
        String operator = "";

        while (true) {
            try {
                System.out.print("Enter first number: ");
                num1 = input.nextFloat();
                input.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        while (true) {
            System.out.print("Enter operator (+,-,×,÷): ");
            operator = input.nextLine();

            if (operator.equals("+") ||
                operator.equals("-") ||
                operator.equals("×") ||
                operator.equals("÷")) {
                break;
            }

            System.out.println("Invalid input! Try again.");
        }

        while (true) {
            try {
                System.out.print("Enter second number: ");
                num2 = input.nextFloat();

                if (operator.equals("÷") && num2 == 0) {
                    System.out.println("Cannot be divided by zero.");
                    continue;
                }

                break;

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        if (operator.equals("+")) {
            System.out.printf("%.2f + %.2f = %.2f\n",
                num1, num2, num1 + num2);
        } else if (operator.equals("-")) {
            System.out.printf("%.2f - %.2f = %.2f\n",
                num1, num2, num1 - num2);
        } else if (operator.equals("×")) {
            System.out.printf("%.2f × %.2f = %.2f\n",
                num1, num2, num1 * num2);
        } else if (operator.equals("÷")) {
            System.out.printf("%.2f ÷ %.2f = %.2f\n",
                num1, num2, num1 / num2);
        }
    }
}
