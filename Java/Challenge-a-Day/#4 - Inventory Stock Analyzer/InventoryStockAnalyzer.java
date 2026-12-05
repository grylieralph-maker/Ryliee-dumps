import java.util.HashMap;
import java.util.Map;

public class InventoryStockAnalyzer {
    public static void main(String[] args) {

        HashMap<String, Integer> products = new HashMap<>();

        products.put("Rice",25);
        products.put("Eggs",0);
        products.put("Milk",12);
        products.put("Bread",8);
        products.put("Coffee",12);
        products.put("Sugar",30);

        System.out.println("Total product types: "+products.size());

    }
}
