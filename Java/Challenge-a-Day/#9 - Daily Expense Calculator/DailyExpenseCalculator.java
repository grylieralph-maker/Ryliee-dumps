import java.util.Scanner;

public class DailyExpenseCalculator {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter attempts: ");
        int attempt = input.nextInt();
        int[]expenses = new int[attempt];
        for (int i = 0; i < attempt;i++){
            System.out.print("Enter expenses: ");
            int expense = input.nextInt();
            expenses[i] = expense;
        }
        for (int i = 0; i<attempt; i++){
            System.out.println(expenses[i]);
        }
    }
}
