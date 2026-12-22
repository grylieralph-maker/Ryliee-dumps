import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
import java.util.InputMismatchException;

public class MiniInventoryManagementSystem {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        
        HashMap<String, Integer> inventory = new HashMap<>(
            Map.of(
                "Rice", 25,
                "Milk", 12,
                "Bread", 8,
                "Coffee", 15
            )
        );
        int choice = 0;
    do{        
        System.out.printf("[1] Add a product\n[2] Update a product quantity\n[3] Search for a product\n[4] Remove a product\n[5] Display all products\n[6] Display the number of product types\n[7] Exit\n\n");

        
    try{
        System.out.print("Enter your choice: ");
        choice = input.nextInt();}
        catch(InputMismatchException e){
            System.out.println("Invalid input! Try again");
            input.next();
            continue;        
        }

        
        if (choice == 7){
            System.out.println("Program finished");
        }
        switch(choice){
                
            case 1:{
                input.nextLine();
            while(true){    
                System.out.print("Enter product name: ");
                String productName = input.nextLine();

                if(inventory.containsKey(productName)){
                    System.out.println("Product already exist.");
                    continue;
                }
                else{
                
            while(true){
                try{
                    System.out.print("Enter quantity: ");
                    int quantity = input.nextInt();
                    
                    inventory.put(productName, quantity);
    
                    System.out.printf("\n%s is added.\n\n",productName);
                    break;
                    
            }catch(InputMismatchException e){
                System.out.println("Invalid input");
                input.next();
                continue;
            }}break;}
                }
                break;
            }  
            
            case 2:{
                
                System.out.println("\n=== UPDATE PRODUCT===");
                input.nextLine();
                while(true){
                    
                    System.out.print("Enter product name: ");
                    String change = input.nextLine();
                    
                
                    if(inventory.containsKey(change)){
                        while(true){
                            try{                            System.out.print("Enter product quantity: ");
                            int changeQuantity = input.nextInt();
                        if(changeQuantity > 0){
                            inventory.put(change,changeQuantity);
                            break;
                        }
                        else{
                            System.out.println("Invalid input");
                        }}catch(InputMismatchException e){
                                System.out.println("Invalid input.");
                                input.next();
                                continue;
                                
                        }break;
                        
                        }
                    
                    
                        
                    
                }else{
                    System.out.println("Product not found!");
                    }break;}
            }
                break;
            case 3:{
                System.out.println("===SEARCH PRODUCT===");
                while(true){
                    
                    System.out.print("Enter product name: ");
                    String searchName = input.nextLine();
                    if(inventory.containsKey(searchName)){
                         System.out.println(searchName+" : "+inventory.get(searchName));
                        break;
                    }
                    else{
                        System.out.println("Product not found");
                    }
                }break;
            }
                
            
            case 4:{
                System.out.println("\n===REMOVE PRODUCT===");
                input.nextLine();
                while(true){
                    
                    System.out.print("Enter product name: ");
                    String remove = input.nextLine();
                    
                
                    if(inventory.containsKey(remove)){
                        inventory.remove(remove);
                        break;
                    }
                    else{
                        System.out.println("Product not found!");
                    }
                }
                break;
            }
            case 5:{
                for(Map.Entry<String, Integer> product : inventory.entrySet()){
                    System.out.printf("%s : %d\n",product.getKey(), product.getValue());
                }
                System.out.println();
                break;
            }
            case 6:{
                System.out.println("Total product types: "+inventory.size());

                System.out.println();
                break;
                
            }
            default:{
                System.out.println("Invalid choice! Try again.");
            }    
        }
        
    }while(choice != 7);
        
    }
}
