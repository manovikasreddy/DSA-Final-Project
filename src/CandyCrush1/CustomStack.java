package CandyCrush1;

public class CustomStack {
    Move[] data;
    int top;

    CustomStack() {
        data = new Move[100];
        top  = -1;
    }

    void push(Move m) {
        top++;
        data[top] = m;
    }

    Move pop() {
        if (top == -1) return null;
        Move m = data[top];
        top--;
        return m;
    }

    boolean isEmpty() {
        return top == -1;
    }

    void display() {
        if (top == -1) {
            System.out.println("  [Stack] No moves yet.");
            return;
        }
        System.out.println("  [Stack] Move History:");
        int count = 1;
        for (int i = top; i >= 0; i--) {
            System.out.println("   " + count + ". " + data[i]);
            count++;
        }
    }
}