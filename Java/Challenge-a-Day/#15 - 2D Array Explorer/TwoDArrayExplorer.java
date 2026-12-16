public class TwoDArrayExplorer {
    public static void main(String[] args) {
        int[][] scores = {
        {90, 85, 92},
        {78, 88},
        {95, 91, 89, 87}};

        for(int[] students : scores){
            for(int score : students){
                System.out.print(score+" ");
            }
            System.out.println();
        }
    }
}
