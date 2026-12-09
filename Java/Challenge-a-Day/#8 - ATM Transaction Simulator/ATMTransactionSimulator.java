import java.util.Scanner;

public class ATMTransactionSimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 5000.00;
        boolean running = true;

        while (running) {
            System.out.println("\n===== ATM MACHINE =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("\nEnter choice: ");

            int choice = input.nextInt();

            // TODO: Process the user's choice.
            // TODO: Validate deposit and withdrawal amounts.
            // TODO: Update and display the balance when a transaction succeeds.
            // TODO: Stop the loop when the user chooses Exit.
        }

        input.close();
    }
}
