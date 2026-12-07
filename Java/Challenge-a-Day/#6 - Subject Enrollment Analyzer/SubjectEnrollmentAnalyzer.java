import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class SubjectEnrollmentAnalyzer {
    public static void main(String[] args) {
        HashMap<String, Integer> subs = new HashMap<>();
        String[] subjects = {"Java", "Math", "Java", "English", "Math", "Java", "Science", "English", "Math"};

        int highest = 0;

        for (int i = 0; i < subjects.length; i++) {
            subs.put(subjects[i], subs.getOrDefault(subjects[i], 0) + 1);
        }

        System.out.printf("Total enrollments: %d\n", subjects.length);
        System.out.printf("Unique subjects: %d\n\n", subs.size());

        for (Map.Entry<String, Integer> sub : subs.entrySet()) {
            System.out.printf("%s: %d\n", sub.getKey(), sub.getValue());

            if (sub.getValue() > highest) {
                highest = sub.getValue();
            }
        }

        String[] highestSub = new String[subs.size()];
        int inc = 0;

        for (Map.Entry<String, Integer> sub : subs.entrySet()) {
            if (sub.getValue() == highest) {
                highestSub[inc] = sub.getKey();
                inc++;
            }
        }

        System.out.println("Highest enrollment: " + highest);
        System.out.println("Most enrolled subject: "
                + Arrays.toString(Arrays.copyOf(highestSub, inc)));
    }
}
