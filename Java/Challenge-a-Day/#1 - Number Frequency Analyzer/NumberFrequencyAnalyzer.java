public class NumberFrequencyAnalyzer {
    public static void main(String[] args) {
        int[] numbers = {7, 12, 7, 5, 20, 7, 15, 12};

        int sum = 0;
        int even = 0;
        int odd = 0;
        int highest = numbers[0];
        int lowest = numbers[0];
        int seven = 0;
        
        for (int i = 0; i < numbers.length; i++){
            
            sum += numbers[i];
            if (numbers[i] % 2 == 0){
                even++;
            }
            else{
                odd++;
            }

            if (numbers[i] > highest){
                highest = numbers[i];
            }
            if (numbers[i] < lowest){
                lowest = numbers[i];
            }
            if (numbers[i] == 7){
                seven ++;
            }
            
        }

        double ave = (double)sum / numbers.length;
        
        System.out.println("Total elements: "+numbers.length);
        System.out.println("Even numbers: "+even);
        System.out.println("Odd numbers: "+odd);
        System.out.println("Number 7 appears: "+seven+" times");
        System.out.println("Highest: "+highest);
        System.out.println("Lowest: "+lowest);
        System.out.println("Sum: "+sum);
        System.out.println("Average: "+ave);
        
    }
}
