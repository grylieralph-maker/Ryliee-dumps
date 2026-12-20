public class WeeklySalesGridAnalyzer {
    public static void main(String[] args) {
        int total = 0;
        String[] shifts = {"Morning","Afternoon","Evening"};
        int[][] sales = {
            {1200, 1500, 900},
            {1000, 1800, 1100},
            {1400, 1300, 1600},
            {900, 1200, 1000},
            {1700, 1600, 1900}
        };
        int overallTotal = 0;
        int day = 1;
        int highest = sales[0][0];
        String shift = shifts[0];

        for(int i = 0; i < shifts.length; i++){
            System.out.print(shifts[i] + "     ");
        }
        System.out.print("     " + "Daily Total");
        System.out.println();

        for(int i = 0; i < sales.length; i++){
            for(int j = 0; j < sales[i].length; j++){
                total += sales[i][j];
                System.out.print(sales[i][j] + "          ");

                if(sales[i][j] > highest){
                    highest = sales[i][j];
                    shift = shifts[j];
                    day = i + 1;
                }
            }
            System.out.print("      " + total);
            overallTotal += total;
            total = 0;
            System.out.println();
        }

        System.out.printf("Highest: %d, %s, day %d \n", highest, shift, day);
        System.out.println("Overall total: " + overallTotal);
    }
}
