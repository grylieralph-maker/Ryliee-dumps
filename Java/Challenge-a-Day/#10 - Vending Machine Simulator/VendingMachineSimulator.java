import java.util.Scanner;

public class VendingMachineSimulator {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in);

        float balance = 100;
        boolean bought = false;
        while(true){
            System.out.println("(1) View Balance\n(2) Buy Product\n(3) Exit\n");
            System.out.print("Enter choice: ");
            String choice = input.nextLine();
            
            if (choice.equals("3")){
                System.out.println("Program finished!");
                break;
            }
            switch(choice){
                    case "1":{
                        System.out.printf("Balance: %.2f\n\n",balance);
                        break;
                    }
                    case "2":{
                        
                        while(true){
                            System.out.println("(1) Chips: ₱15.00\n(2) Biscuits: ₱20.00\n(3) Soda: ₱25.00\n(4) Chocolates: ₱30.00 \n(5) Sandwich: ₱40.00");
                            System.out.print("Choose a product:  ");
                            String product = input.nextLine();

                            switch(product){
                                case "1":{
                                    if(balance <=0 || balance < 15){
                                        System.out.println("Infuficent balance!");
                                            }
                                    else{
                                    System.out.println("Purchase successful! You bought Chips");
                                    System.out.printf("Remaining balance: ₱%.2f\n",(balance -= 15));}
                                    
                                    break;
                                }
                                 case "2":{
                                     if(balance <=0 || balance < 20){
                                        System.out.println("Infuficent balance!");}
                                     else{
                                    System.out.println("Purchase successful! You bought Biscuits");
                                    System.out.printf("Remaining balance: ₱%.2f\n",(balance -= 20));}
                                     
                                     break;
                                 }
                                 case "3":{
                                     if(balance <=0 || balance < 25){
                                        System.out.println("Infuficent balance!");}
                                     else{
                                    System.out.println("Purchase successful! You bought Soda");
                                    System.out.printf("Remaining balance: ₱%.2f\n",(balance -= 25));}
                                     
                                     break;
                                     
                                }
                                 case "4":{
                                     if(balance <=0 || balance < 30){
                                        System.out.println("Infuficent balance!");}
                                     else{
                                    System.out.println("Purchase successful! You bought Chocolates");
                                    System.out.printf("Remaining balance: ₱%.2f\n",(balance -= 30));}
                                     
                                     break;
                                     
                                 } 
                                 case "5":{
                                     if(balance <=0 || balance < 40){
                                        System.out.println("Infuficent balance!");}
                                     else{
                                    System.out.println("Purchase successful! You bought Sandwich");
                                    System.out.printf("Remaining balance: ₱%.2f\n",(balance -= 40));}
                                     
                                     break;
                                     
                                 } 
                                default:{
                                    System.out.println("Invalid choice. Try again");
                                    break;
                                }   
                            }
                            
                            
                       break; }
                        
                    }
                    break;
                default:{
                    System.out.println("Invalid choice!");
                    break;}
                }
            }
        }
    }

