import java.util.Scanner;
    
public class ATMTransactionSimulator {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);

        float balance = 5000;
        float amount;
        int choice;
        do{
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit\n");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            if (choice == 1){
                System.out.printf("Current Balance: %.2f",balance);
            }
            else if(choice == 2){
                while(true){
                System.out.print("Enter deposit amount: ");
                amount = input.nextFloat();
                if (amount <= 0){
                    System.out.println("Invalid amount! Check your balance and try again.");
                }
                else{
                    balance+=amount;
                    System.out.println("Deposit Successful!");
                    System.out.printf("New Balance: %.2f\n\n",balance);
                    break;
                }
            }
            }        
            else if(choice == 3){
                while(true){
                System.out.print("Enter withdrawal amount: ");
                amount = input.nextFloat();
                if (amount <= 0 || amount > balance){
                    System.out.println("Invalid amount! Check your balance and try again.");
                }
                else{
                    balance-=amount;
                    System.out.println("Withdrawal Successful!");
                    System.out.printf("New Balance: %.2f\n\n",balance);
                    break;
            }
        }
            }
            else if(choice == 4){
                System.out.println("Thank you for using our ATM");
            }
            else{
                System.out.println("Invalid choice!");
            }
        }while(choice !=4);
            
        }
    }
