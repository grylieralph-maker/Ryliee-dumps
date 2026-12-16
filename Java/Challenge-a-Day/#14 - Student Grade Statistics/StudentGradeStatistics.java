import java.util.Scanner;
import java.util.InputMismatchException;

public class StudentGradeStatistics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int students = 0;
        double total = 0;
        double high = 0;
        double low = 101;
        int passed = 0;
        
        while(true){
            try{
                System.out.print("Number of students: ");
                students = input.nextInt();

                if(students <= 0){
                    System.out.println("Invalid input");
                }
                else{
                    break;
                }
            }catch(InputMismatchException e){
                System.out.println("Invalid input");
                input.next();
                continue;
            }
        }

        for(int i = 1; i <= students; i++){
            while(true){
                try{
                    System.out.printf("Student %d grade: ",i);
                    double grade = input.nextDouble();
                    
                    if(grade < 0 || grade >100){
                        System.out.println("Invalid input");
                    }
                    else{
                        if(grade >= 75){
                            passed++;
                        }
                        if(grade > high){
                            high = grade;
                        }
                        if(grade < low){
                            low = grade;
                        }
                        total += grade;
                        break;
                    }    
                }catch(InputMismatchException e){
                    System.out.println("Invalid input");
                    input.next();
                    continue;
                }
            }     
        }
        System.out.println("Total grades: "+total);
        System.out.printf("Average grade: %.2f\n",(total/students));
        System.out.println("Highest grade: "+high);        
        System.out.println("Lowest grade: "+low);
        System.out.println("Passed: "+passed);

    }
}
