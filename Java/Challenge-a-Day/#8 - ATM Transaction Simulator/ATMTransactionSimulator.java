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
                System.out.println("Current Balance: "+balance);
            }
            else if(choice == 2){
                System.out.println("Enter deposit amount: ");
                amount = input.nextFloat();
                balance+=amount;
                System.out.println("Deposit Successful!");
                System.out.printf("New Balance: %.2f\n\n",balance);
                
            }
            else if(choice == 3){
                System.out.print("Enter withdrawal Amount: ");
                amount = input.nextFloat();
                balance-=amount;
                System.out.println("Withdrawal Successful!");
                System.out.printf("New Balance: %.2f\n\n",balance);
            }
            else if(choice == 4){
                System.out.println("Thankyou for using our ATM");
            }
            else{
                System.out.println("Invalid choice!");
            }
        }while(choice !=4);
            
        }
    }

