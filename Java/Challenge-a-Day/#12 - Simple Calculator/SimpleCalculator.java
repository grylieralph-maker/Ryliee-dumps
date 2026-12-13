import java.util.Scanner;
import java.util.InputMismatchException;

public class SimpleCalculator {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter first number: ");
                float num1 = input.nextFloat();

                System.out.print("Enter operator(+,-,×,÷): ");
                char operator = input.next().charAt(0);

                System.out.print("Enter second number: ");
                float num2 = input.nextFloat();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again");
                continue;
            }
        }
    }
}
