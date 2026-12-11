import java.util.HashMap;
import java.util.Map;

public class ScoreCategoryAnalyzer {
    public static void main(String[] args) {

    HashMap<String, Integer> category = new HashMap<>();
        
    int[] scores = {85, 42, 76, 90, 58, 100, 67, 39, 76, 88, 101, -5};

        for(int i = 0; i < scores.length;i++){
            if (scores[i]>100 || scores[i]<0){
                category.put("Invalid",category.getOrDefault("Invalid",0)+1);
            }                
            else if(scores[i]>= 90){
                category.put("Excellent",category.getOrDefault("Excellent",0)+1);
            }
            else if (scores[i]>= 75){
                category.put("Passed",category.getOrDefault("Passed",0)+1);
            }
            else if (scores[i]>= 50){
                category.put("Needs Improvement",category.getOrDefault("Needs Improvement",0)+1);
            }
            else{
                category.put("Failed",category.getOrDefault("Failed",0)+1);
            }
            
            
        }
        System.out.println("Total scores: "+scores.length);
        
        for (Map.Entry<String,Integer> cat : category.entrySet()){
            System.out.println(cat.getKey()+" : "+cat.getValue());
        }
        int valid = 0;

        valid = scores.length - category.getOrDefault("Invalid",0);

        System.out.println("Valid : "+valid);
    }
}
