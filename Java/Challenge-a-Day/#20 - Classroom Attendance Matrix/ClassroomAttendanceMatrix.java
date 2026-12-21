public class ClassroomAttendanceMatrix {
    public static void main(String[] args) {
        int[][] attendance = {
            {1, 1, 0, 1, 1},
            {1, 0, 1, 1, 1},
            {1, 1, 1, 0, 1},
            {0, 1, 1, 1, 0}
        };
        int totalPresent = 0;
        int total = 0;
        int present = 0;

        for(int i = 0; i<attendance.length;i++){
            for(int j = 0; j < attendance[i].length;j++){
                total++;

                if(attendance[i][j] == 1){
                    present++;
                    totalPresent++;
                }
            }
            System.out.printf("Student %d was present for %d days\n",i+1,present);
            present = 0;
        }
        System.out.printf("\nTotal present records: %d out of %d\n",totalPresent,total);
        System.out.printf("Overall attendance: %.0f%%",(((double)totalPresent/total)*100));
    }
}
