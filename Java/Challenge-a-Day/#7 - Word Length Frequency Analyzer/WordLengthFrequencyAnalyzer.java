import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class WordLengthFrequencyAnalyzer {
    public static void main(String[] args) {
        String[] words = {"java", "map", "code", "loop", "array", "if", "class", "int", "data", "list"};
        HashMap<Integer,Integer> lengths = new HashMap<>();
        System.out.println("Total words: "+words.length);
        
        for( int i = 0; i<words.length; i++){
            int text_count = words[i].length();
            lengths.put(text_count,lengths.getOrDefault(text_count,0)+1);
        }
        int[] most_common = new int[lengths.size()];
        int highest = 0;
        int common = 0;
        
        System.out.printf("Different word lengths: %d\n",lengths.size());  
        
        for(Map.Entry<Integer,Integer>len : lengths.entrySet()){
            System.out.println("Length "+len.getKey()+" : "+len.getValue());
            if(len.getValue() > highest){
                highest = len.getValue();
            }
            
        }
        for(Map.Entry<Integer,Integer>len : lengths.entrySet()){
            if(len.getValue() == highest){
                most_common[common] = len.getKey();
                common++;
            }
            
        }
        most_common = Arrays.copyOf(most_common,common);
        System.out.println("\nHighest frequency: "+highest);
        System.out.println("Most common word length: "+Arrays.toString(most_common));
    }
}
