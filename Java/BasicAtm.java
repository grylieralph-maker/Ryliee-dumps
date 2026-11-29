import java.util.Scanner;

public class BasicAtm{
    public static void main(String[]args){

        Scanner input = new Scanner(System.in);


        double balance = 10000;        
        while (true){
            
            System.out.println("(1) Withdraw");
            System.out.println("(2) Deposit");
            System.out.println("(3) View Balance");
            System.out.println("(0) Exit");
            System.out.print("Enter your choice: ");
            
            int choice = input.nextInt();

            if (choice == 0){
                System.out.println("Program ended.");
                break;
            }

            switch(choice){
                                    
                
                case 1:{
                    System.out.println("Withdraw");
                    System.out.print("Enter ammount: ");
                    double amm = input.nextDouble();

                    balance -= amm;
                    break;
                    
                }
                case 2:{
                    System.out.println("Deposit");
                    System.out.print("Enter ammount: ");
                    double amm = input.nextDouble();
                    balance += amm;
                    break;
                }
                case 3:{
                    System.out.println("View Balance");
                    System.out.println(balance);
                    break;
                }
                
                
                    
                default:{
                    System.out.println("invalid input");
                    break;
                    
                }
                    
            
                    
            
        }
    }
    }}