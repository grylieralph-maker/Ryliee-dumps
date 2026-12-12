import java.util.Scanner;

public class StudySessionAnalyzer {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        int total = 0;
        int sessionsAtLeast60 = 0;
        while(true){

            System.out.print("How many sessions will you record? ");
            int sessions = input.nextInt();
            if(sessions <= 0){
                System.out.println("Invalid input");

            }
            else{
                for (int i = 1; i <= sessions ;i++){
                    while(true){
                        System.out.printf("Session %d minutes: ",i);
                        int session = input.nextInt();
                        if(session <= 0){
                            System.out.println("Invalid input");
                        }
                        else{
                            total += session;

                            if(session >= 60){
                                sessionsAtLeast60++;
                            }
                            break;
                        }
                    }
                }
                System.out.printf("Total study time: %d minutes\n",total);
                System.out.printf("Average sessions: %d minutes\n",total / sessions);
                System.out.println("Sessions of at least 60 minutes: "+sessionsAtLeast60);
                break;
            }
        }
    }
}