import java.util.HashMap;
import java.util.Map;

public class ProductStockAlertAnalyzer {
    public static void main(String[] args) {
        HashMap<String, Integer> inventory = new HashMap<>();

        inventory.put("Notebook", 12);
        inventory.put("Pen", 4);
        inventory.put("Pencil", 0);
        inventory.put("Folder", 7);
        inventory.put("Eraser", 2);

        int totalQuantity = 0;
        int lowStocks = 0;

        System.out.println("=== ALL PRODUCTS ===");
        for (Map.Entry<String, Integer> items : inventory.entrySet()) {
            System.out.println(items.getKey() + " - " + items.getValue());
        }

        System.out.println("\n=== LOW STOCK PRODUCT ===");
        for (Map.Entry<String, Integer> product : inventory.entrySet()) {
            totalQuantity += product.getValue();

            if (product.getValue() <= 5) {
                System.out.println(product.getKey() + " - " + product.getValue());
                lowStocks++;
            }
        }

        System.out.println("\n=== OUT OF STOCK ===");
        for (Map.Entry<String, Integer> item : inventory.entrySet()) {
            if (item.getValue() == 0) {
                System.out.println(item.getKey());
            }
        }

        System.out.println("\nTotal inventory quantity: " + totalQuantity);
        System.out.println("Number of low stock product: " + lowStocks);
    }
}