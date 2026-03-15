package CandyCrush1;

public class Move {
    int level;
    int score;
    String action;

    Move(int level, int score, String action) {
        this.level  = level;
        this.score  = score;
        this.action = action;
    }

    public String toString() {
        return "[Level=" + level + " | Score=" + score + " | Action=" + action + "]";
    }
}