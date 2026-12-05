import java.util.HashMap;
import java.util.Map;

public class InventoryStockAnalyzer {
    public static void main(String[] args) {

        HashMap<String, Integer> products = new HashMap<>();
        
        int total = 0;
        int high = Integer.MIN_VALUE;      
        String highest_product = "";
        int no_stock = 0;
        
        products.put("Rice",25);
        products.put("Eggs",0);
        products.put("Milk",12);
        products.put("Bread",8);
        products.put("Coffee",12);
        products.put("Sugar",30);

        System.out.println("Product stock: ");
        for (Map.Entry<String, Integer>product : products.entrySet()){
            total += product.getValue();
            if (product.getValue() > high){
                high = product.getValue();
                highest_product = product.getKey();
            
            
            }
            if (product.getValue() == 0){
                no_stock++;
            }
            System.out.println(product.getKey()+" : "+product.getValue());
        }
        System.out.println();
        System.out.println("Total product types: "+products.size());
        System.out.println("Total units in stock: "+total);
        System.out.println("Highest stock: "+ highest_product +" ("+high+")");
        System.out.println("Out of stock: "+no_stock);
    }
}
