import java.util.Map;
import java.util.HashMap;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        String[] language = {"java", "python", "java", "ruby", "python", "java", "html"};
        int unique = 0;
        
        HashMap<String,Integer> frequency = new HashMap<>();
        for (int i = 0; i < language.length; i++) {
            if (! frequency.containsKey(language[i])){
                unique++;
            }
    frequency.put(language[i],frequency.getOrDefault(language[i], 0) + 1);
               }

        System.out.println("Total words: "+ language.length);
        System.out.println("Unique words: "+ unique);
        
        for (Map.Entry<String, Integer> freq : frequency.entrySet()){
        System.out.println(freq.getKey()+" : "+freq.getValue());
        
    }
        
}}
