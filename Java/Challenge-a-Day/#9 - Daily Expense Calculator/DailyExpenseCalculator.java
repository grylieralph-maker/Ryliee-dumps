import java.util.Scanner;

public class DailyExpenseCalculator {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        int attempt = 0; 
        while (true){
            System.out.print("How many expenses? ");
            attempt = input.nextInt();
            if(attempt <= 0){
                System.out.println("Invalid input!");
            }
            else{
                break;
            }
        }
        int[]expenses = new int[attempt];
        
        float total = 0;
        int higher = 0;
        for (int i = 0; i < attempt;i++){
            while (true){
                System.out.printf("Enter expense %d: ",i+1);
                    int expense = input.nextInt();
                if(expense != 0){
                    
                    expenses[i] = expense;
                    break;
                }
                else{
                    System.out.println("Invalid input");
                }
            
        }
        }
        float high = expenses[0];
        float low = expenses[0];
        System.out.println();
        
        for (int i = 0; i<attempt; i++){
            total += expenses[i];
            System.out.printf("Expense %d: %d\n",i+1,expenses[i]);
            if(expenses[i] > high){
                high = expenses[i];
            }
            if(expenses[i] < low){
                low = expenses[i];
            }
            if(expenses[i] > 500){
                higher++;
            }
        }
        System.out.println("\nTotal expense: "+total);
        System.out.println("Average expense: "+(total / expenses.length));
        System.out.println("Highest expense: "+high);
        System.out.println("Lowest expense: "+low);
        System.out.println("Higher than 500: "+higher);
        
        
    
}
}