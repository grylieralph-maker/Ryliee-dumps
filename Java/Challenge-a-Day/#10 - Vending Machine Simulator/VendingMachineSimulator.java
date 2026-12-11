import java.util.Scanner;

public class VendingMachineSimulator {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in);

        float balance = 100;
        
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
                            System.out.print("Enter amount: ");
                            float amount = input.nextFloat();
                            input.nextLine();
                            if(amount > balance || amount<=0){
                                System.out.println("Invalid!");
                            }
                            else{
                                balance -= amount;
                                System.out.printf("Remaining Balance: %.2f \n\n",balance);
                                break;
                            }
                            
                    }break;
                    }
                default:{
                    System.out.println("Invalid choice!");
                    break;
                }
            }
        }
    }
}
