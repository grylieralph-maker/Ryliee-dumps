import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StudentSubjectScoreAnalyzer {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Integer>> scores = new HashMap<>();

        scores.put("Ria", new ArrayList<>(Arrays.asList(88, 76, 91)));
        scores.put("Ken", new ArrayList<>(Arrays.asList(70, 82, 75)));
        scores.put("Mia", new ArrayList<>(Arrays.asList(95, 93, 89)));
        scores.put("Leo", new ArrayList<>(Arrays.asList(64, 72, 68)));

        // Write your analysis below.
    }
}
