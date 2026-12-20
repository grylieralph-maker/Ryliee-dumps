public class WeeklySalesGridAnalyzer {
    public static void main(String[] args) {
        int total = 0;
        
        int[][] sales = {
            {1200, 1500, 900},
            {1000, 1800, 1100},
            {1400, 1300, 1600},
            {900, 1200, 1000},
            {1700, 1600, 1900}
        };
        int highest = sales[0][0];
        
        System.out.println("Morning      Afternoon      Evening     Daily Total");
        for(int i = 0; i < sales.length; i++ ){
            for(int j = 0; j < sales[i].length ;j++){
                
                total += time;
                System.out.print(time+"          ");
                if(time > highest){
                    highest = time;
                }
                
            } System.out.print("      "+total);
            total = 0;
            System.out.println();
        }
        
    }
}
