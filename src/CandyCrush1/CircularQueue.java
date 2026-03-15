package CandyCrush1;

public class CircularQueue {
    int[] queue;
    int front;
    int rear;
    int size;

    CircularQueue() {
        queue = new int[5];
        front = 0;
        rear  = -1;
        size  = 0;
    }

    boolean isEmpty() { return size == 0; }
    boolean isFull()  { return size == 5; }

    void enqueue(int minutes) {
        if (isFull()) {
            System.out.println("  [Queue] Full! Max 5 pending.");
            return;
        }
        rear = (rear + 1) % 5;
        queue[rear] = minutes;
        size++;
        System.out.println("  [Queue] Refill queued -> " + minutes + " min | Pending: " + size);
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("  [Queue] No pending refills.");
            return -1;
        }
        int m = queue[front];
        front = (front + 1) % 5;
        size--;
        return m;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("  [Queue] Empty.");
            return;
        }
        System.out.print("  [Refill Queue] -> ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % 5] + " min");
            if (i < size - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}