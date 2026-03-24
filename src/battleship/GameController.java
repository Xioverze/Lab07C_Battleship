package battleship;

public class GameController {

    private final Board     board;
    private final GameState gameState;

    public GameController() {
        board     = new Board();
        gameState = new GameState();
    }

    public void newGame() {
        board.reset();
        gameState.reset();
    }

    public ShotResult fire(int row, int col) {
        Ship hitShip = board.fire(row, col);

        if (hitShip != null) {
            // HIT
            boolean sunk    = hitShip.isSunk();
            boolean allSunk = board.allShipsSunk();
            boolean won     = gameState.recordHit(allSunk);
            return new ShotResult(true, false, hitShip, sunk, won, false);
        } else {
            // MISS
            boolean newStrike = gameState.recordMiss();
            boolean lost      = gameState.isGameOver() && !gameState.isPlayerWon();
            return new ShotResult(false, newStrike, null, false, false, lost);
        }
    }

    public Board     getBoard()     { return board;     }
    public GameState getGameState() { return gameState; }
}