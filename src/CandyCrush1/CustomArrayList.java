package CandyCrush1;

public class CustomArrayList {
    int[] levels;
    int[] scores;
    int size;

    CustomArrayList() {
        levels = new int[100];
        scores = new int[100];
        size   = 0;
    }

    void add(int level, int score) {
        levels[size] = level;
        scores[size] = score;
        size++;
    }

    void removeLast() {
        if (size > 0) size--;
    }

    void display() {
        if (size == 0) {
            System.out.println("  No scores yet.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("   Level " + levels[i] + "  ->  Score: " + scores[i]);
        }
    }

    void bubbleSortDescending() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (scores[j] < scores[j + 1]) {
                    int tL    = levels[j];
                    int tS    = scores[j];
                    levels[j] = levels[j + 1];
                    scores[j] = scores[j + 1];
                    levels[j + 1] = tL;
                    scores[j + 1] = tS;
                }
            }
        }
    }

    int totalScore() {
        int total = 0;
        for (int i = 0; i < size; i++) total += scores[i];
        return total;
    }
}