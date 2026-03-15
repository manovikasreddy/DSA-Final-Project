package CandyCrush1;
import java.util.Scanner;

public class CandyCrushGame {

    static MaxHeap         leaderboard  = new MaxHeap();
    static PlayerSession[] players      = new PlayerSession[10];
    static int             totalPlayers = 0;
    static int             currentIndex = -1;
    static Scanner         sc           = new Scanner(System.in);

    static PlayerSession current() {
        return players[currentIndex];
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("  CANDY CRUSH - Midnight Challenge");
        System.out.println("==================================");

        while (true) {

            System.out.println();
            System.out.println(" [1]AddPlayer  [2]SwitchPlayer   [3]Play   [4]Undo   [5]Refill");
            System.out.println("[6]Leaderboard   [7]Scores   [8]Lives   [9]ShowPlayers   [0]Exit");

            if (currentIndex >= 0) {
                System.out.println("Player: " + current().name + " | Lives: " + current().lives + "/5");
            }

            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                // ── Add New Player ──
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                players[totalPlayers] = new PlayerSession(name);
                currentIndex = totalPlayers;
                totalPlayers++;
                System.out.println("  Welcome, " + name + "! Lives: 5/5");

            } else if (choice.equals("2")) {
                // ── Switch Player ──
                if (totalPlayers == 0) {
                    System.out.println("  No players yet!");
                } else {
                    System.out.println("  Players:");
                    for (int i = 0; i < totalPlayers; i++) {
                        System.out.println("  " + (i + 1) + ". " + players[i].name + " | Lives: " + players[i].lives + "/5");
                    }
                    System.out.print("  Select number: ");
                    String sel = sc.nextLine();
                    int selNum = Integer.parseInt(sel);
                    currentIndex = selNum - 1;
                    System.out.println("  Switched to: " + current().name);
                }

            } else if (choice.equals("3")) {
                // ── Play a Level ──
                if (currentIndex < 0) {
                    System.out.println("  Add a player first!");
                } else if (current().lives == 0) {
                    System.out.println("  No lives! Choose 5 to refill.");
                } else {
                    System.out.print("Enter Level: ");
                    int level = Integer.parseInt(sc.nextLine());

                    System.out.print("Did you fail this level? (yes/no): ");
                    String fail = sc.nextLine();

                    if (fail.equals("yes")) {
                        current().lives--;
                        current().moveStack.push(new Move(level, 0, "FAIL"));
                        System.out.print("Enter refill wait time (minutes): ");
                        int mins = Integer.parseInt(sc.nextLine());
                        current().lifeQueue.enqueue(mins);
                        System.out.println("  Level " + level + " failed! Life lost. Lives: " + current().lives + "/5");
                        if (current().lives == 0) {
                            System.out.println("  No lives left! Choose 5 to refill.");
                        }
                    } else {
                        System.out.print("Enter Score: ");
                        int score = Integer.parseInt(sc.nextLine());
                        current().moveStack.push(new Move(level, score, "COMPLETE"));
                        current().levelScores.add(level, score);
                        leaderboard.insertOrUpdate(current().name, score);
                        System.out.println("  Level " + level + " completed! Score: " + score);
                        System.out.println("  Top Score Now -> " + leaderboard.peekMax());
                    }
                }

            } else if (choice.equals("4")) {
                // ── Undo ──
                if (currentIndex < 0) {
                    System.out.println("  No active player!");
                } else if (current().moveStack.isEmpty()) {
                    System.out.println("  Nothing to undo!");
                } else {
                    Move undone = current().moveStack.pop();
                    System.out.println("  Undo done! Removed: " + undone);
                    if (undone.action.equals("COMPLETE")) {
                        current().levelScores.removeLast();
                        System.out.println("  Score removed. Retry Level " + undone.level + " -> choose 3.");
                    }
                    if (undone.action.equals("FAIL")) {
                        current().lives++;
                        System.out.println("  Life restored! Lives: " + current().lives + "/5");
                    }
                }

            } else if (choice.equals("5")) {
                // ── Refill Life ──
                if (currentIndex < 0) {
                    System.out.println("  No active player!");
                } else {
                    int wait = current().lifeQueue.dequeue();
                    if (wait != -1) {
                        if (current().lives < 5) {
                            current().lives++;
                            System.out.println("  Life refilled! (Wait was: " + wait + " min)");
                            System.out.println("  Lives: " + current().lives + "/5");
                        } else {
                            System.out.println("  Lives already full (5/5)!");
                        }
                    }
                }

            } else if (choice.equals("6")) {
                // ── Leaderboard ──
                leaderboard.displayLeaderboard();

            } else if (choice.equals("7")) {
                // ── My Scores ──
                if (currentIndex < 0) {
                    System.out.println("  No active player!");
                } else {
                    System.out.println("  Scores for: " + current().name);
                    System.out.println("  ---------------------------");
                    current().levelScores.bubbleSortDescending();
                    current().levelScores.display();
                    System.out.println("  ---------------------------");
                }

            } else if (choice.equals("8")) {
                // ── My Lives ──
                if (currentIndex < 0) {
                    System.out.println("  No active player!");
                } else {
                    System.out.println("  Player: " + current().name);
                    System.out.println("  Lives:  " + current().lives + "/5");
                    current().lifeQueue.display();
                }

            } else if (choice.equals("9")) {
                // ── Show All Players ──
                if (totalPlayers == 0) {
                    System.out.println("  No players registered yet!");
                } else {
                    System.out.println("  ====== ALL PLAYERS ======");
                    for (int i = 0; i < totalPlayers; i++) {
                        PlayerSession p = players[i];
                        String tag = (i == currentIndex) ? " <<< ACTIVE" : "";
                        System.out.println("  " + (i + 1) + ". " + p.name
                            + " | Lives: "        + p.lives + "/5"
                            + " | Levels Played: " + p.levelScores.size
                            + " | Total Score: "   + p.levelScores.totalScore()
                            + tag);
                    }
                    System.out.println("  =========================");
                    System.out.println("  Total Players: " + totalPlayers);
                }

            } else if (choice.equals("0")) {
                // ── Exit ──
                System.out.println("  Thanks for playing! Goodbye!");
                sc.close();
                return;

            } else {
                System.out.println("  Invalid! Enter 0 to 9.");
            }
        }
    }
}