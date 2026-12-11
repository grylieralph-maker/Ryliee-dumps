import java.util.Scanner;

public class AttendanceRegister {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Alex","Bea","Chris","Dana","Eli"};
        String[] attendance = new String[names.length];       
        int present = 0;
        int absent = 0;
        System.out.println("===Attendance===");
        System.out.printf("(P) Present%n(A) Absent\n");
        for(int i= 0; i<names.length; i++){
            while(true){
            System.out.printf("%s : ",names[i]);
            String name = input.next().toUpperCase();
            if(name.equals("P") || name.equals("A")){
                if(name.equals("P")){
                    attendance[i] = "Present";
                    present++;
                    break;
                }
                else{
                    attendance[i] = "Absent"; 
                    absent++;
                    break;

                }
            }
            else{
                System.out.println("Invalid input. Enter again");
                
            }
            
            } 
        
        }
        System.out.println("\n===ATENDANCE===\n");
        for( int j = 0; j<names.length; j++){
            System.out.printf("%s : %s \n",names[j], attendance[j]);
        }
        
        System.out.printf("\nTotal students: %d\n", names.length);
        System.out.printf("Present: %d\n",present);
        System.out.printf("Absent: %d\n",absent);
        
    
}}
