import java.util.Scanner;
import java.util.InputMismatchException;

public class CinemaSeatReservationSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] seats = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}};
        int row = 0;
        int column = 0;
        boolean cont = false;
    while(true){   
        while(true){
        try{
            System.out.print("Enter row: ");
            row = input.nextInt();
            break;
        }catch(InputMismatchException e){
            System.out.println("Invalid input! ");
            input.next();
            continue;
        }}
    while(true){        
        try{
            System.out.print("Enter column: ");
            column = input.nextInt();
            break;
        }catch(InputMismatchException e){
            System.out.println("Invalid input! ");
            input.next();
          continue;
        }}
            
        
        try{
            if (seats[row-1][column-1] == 0){
                seats[row-1][column-1] = 1;
                
            }
            else{
                System.out.println("Not available. Choose again");
                 continue;    
            }
            
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Invalid input!");      continue;   
    }
        for(int [] seat : seats){
            for(int available : seat){
                System.out.print(available+" ");
            }
            System.out.println();
        }
    while(true){    
    
        System.out.print("Continue[y/n]? ");
        char choice = Character.toLowerCase(input.next().charAt(0));

        if (choice == 'y') {
            cont = true;
            break;
        }
        else if (choice == 'n') {
            cont = false;
            break;
        }
        else{
            System.out.println("Invalid input");
        }}

    
    if(cont){
        continue;
    }
    else{
        System.out.println("Program finish");
        break;
    }}}
    

        
    }


