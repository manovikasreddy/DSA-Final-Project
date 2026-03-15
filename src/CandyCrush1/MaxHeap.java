package CandyCrush1;

public class MaxHeap {
    String[] names;
    int[]    scores;
    int      size;

    MaxHeap() {
        names  = new String[50];
        scores = new int[50];
        size   = 0;
    }

    int parent(int i)     { return (i - 1) / 2; }
    int leftChild(int i)  { return 2 * i + 1; }
    int rightChild(int i) { return 2 * i + 2; }

    void swap(int i, int j) {
        String tn = names[i]; int ts = scores[i];
        names[i]  = names[j]; scores[i] = scores[j];
        names[j]  = tn;       scores[j] = ts;
    }

    void heapifyUp(int i) {
        while (i > 0 && scores[i] > scores[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    void heapifyDown(int i) {
        int largest = i;
        int l = leftChild(i), r = rightChild(i);
        if (l < size && scores[l] > scores[largest]) largest = l;
        if (r < size && scores[r] > scores[largest]) largest = r;
        if (largest != i) { swap(i, largest); heapifyDown(largest); }
    }

    void insertOrUpdate(String name, int score) {
        for (int i = 0; i < size; i++) {
            if (names[i].equals(name)) {
                if (score > scores[i]) {
                    scores[i] = score;
                    heapifyUp(i);
                    heapifyDown(i);
                }
                return;
            }
        }
        names[size]  = name;
        scores[size] = score;
        heapifyUp(size);
        size++;
    }

    String peekMax() {
        if (size == 0) return "No scores yet";
        return names[0] + " - " + scores[0];
    }

    String extractMax() {
        if (size == 0) return null;
        String res = names[0] + " - " + scores[0];
        names[0]  = names[size - 1];
        scores[0] = scores[size - 1];
        size--;
        heapifyDown(0);
        return res;
    }

    void displayLeaderboard() {
        if (size == 0) { System.out.println("  No scores yet."); return; }
        String[] tn = new String[size];
        int[]    ts = new int[size];
        int      sz = size;
        for (int i = 0; i < size; i++) { tn[i] = names[i]; ts[i] = scores[i]; }
        System.out.println("  ==== LEADERBOARD ====");
        int rank = 1;
        while (size > 0) {
            System.out.println("  #" + rank + "  " + extractMax());
            rank++;
        }
        System.out.println("  =====================");
        names  = tn; scores = ts; size = sz;
        for (int i = size / 2 - 1; i >= 0; i--) heapifyDown(i);
    }
}