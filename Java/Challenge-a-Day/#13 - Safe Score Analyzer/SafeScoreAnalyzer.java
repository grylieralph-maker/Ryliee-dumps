import java.util.Scanner;
import java.util.InputMismatchException;

public class SafeScoreAnalyzer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0;
        int passed = 0;
        int score = 0;
        
        
    while(true){
        try{
            System.out.print("Number of student: ");
            score = input.nextInt();
                if (score<=0){
                    System.out.println("Invalid input!");
                    
                }
                else{
                    break;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input!");
                input.next();
                continue;
                }}
                    
    
    for(int i = 1 ;i <= score; i++){
        while (true){
            try{
            System.out.printf("Student %d score: ",i);
            double studentScore = input.nextDouble();
                if(studentScore >= 0 && studentScore <= 100){
                    total += studentScore;
                    if(studentScore >= 75){
                    passed++;
                    }
                    break;
                    }
                else{
                    System.out.println("Invalid input");}
                
        }catch(InputMismatchException e){
            System.out.println("Invalid input!");
            input.next();
            continue;
            }}
    
        
    }                          
                                         
        System.out.println("Total score: "+total);
        System.out.printf("Average score: %.2f\n",(total/score));
        System.out.println("Passed: "+ passed);
    }
}