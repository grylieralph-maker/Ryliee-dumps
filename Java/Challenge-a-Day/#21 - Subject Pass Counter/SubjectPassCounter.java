public class SubjectPassCounter {
    public static void main(String[] args) {
        int[][] scores = {
            {85, 72, 90},
            {68, 80, 74},
            {91, 88, 79},
            {70, 65, 82}
        };

        int java = 0;
        int math = 0;
        int english = 0;
        int totalPassingScores = 0;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i][0] >= 75) {
                java++;
            }
            if (scores[i][1] >= 75) {
                math++;
            }
            if (scores[i][2] >= 75) {
                english++;
            }

            for (int j = 0; j < scores[i].length; j++) {
                if (scores[i][j] >= 75) {
                    totalPassingScores++;
                }
            }
        }

        System.out.println("Java: " + java);
        System.out.println("Math: " + math);
        System.out.println("English: " + english);
        System.out.println("Total passing scores: " + totalPassingScores);
    }
}