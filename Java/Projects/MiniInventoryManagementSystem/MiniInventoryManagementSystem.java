import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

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

        System.out.print("Enter your choice: ");
        choice = input.nextInt();
    }while(choice != 7);
        
    }
}
