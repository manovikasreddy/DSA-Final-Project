package CandyCrush1;

public class PlayerSession {
    String          name;
    int             lives;
    CustomStack     moveStack;
    CustomArrayList levelScores;
    CircularQueue   lifeQueue;

    PlayerSession(String name) {
        this.name   = name;
        lives       = 5;
        moveStack   = new CustomStack();
        levelScores = new CustomArrayList();
        lifeQueue   = new CircularQueue();
    }
}