package battleship;

public class GameState {

    public static final int MAX_STRIKES     = 3;
    public static final int MISSES_PER_STRIKE = 5;

    private int missCounter;
    private int strikeCounter;
    private int totalMiss;
    private int totalHit;

    private boolean gameOver;
    private boolean playerWon;

    public GameState() {
        reset();
    }

    public void reset() {
        missCounter   = 0;
        strikeCounter = 0;
        totalMiss     = 0;
        totalHit      = 0;
        gameOver      = false;
        playerWon     = false;
    }

    public boolean recordHit(boolean allSunk) {
        totalHit++;
        missCounter = 0;
        if (allSunk) {
            gameOver  = true;
            playerWon = true;
        }
        return allSunk;
    }

    public boolean recordMiss() {
        totalMiss++;
        missCounter++;
        if (missCounter >= MISSES_PER_STRIKE) {
            missCounter = 0;
            strikeCounter++;
            if (strikeCounter >= MAX_STRIKES) {
                gameOver  = true;
                playerWon = false;
            }
            return true;   // a strike occurred
        }
        return false;
    }

    // ---- Getters ----
    public int getMissCounter()   { return missCounter;   }
    public int getStrikeCounter() { return strikeCounter; }
    public int getTotalMiss()     { return totalMiss;     }
    public int getTotalHit()      { return totalHit;      }
    public boolean isGameOver()   { return gameOver;      }
    public boolean isPlayerWon()  { return playerWon;     }
}