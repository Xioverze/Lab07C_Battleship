package battleship;

public class ShotResult {

    private final boolean hit;
    private final boolean newStrike;
    private final Ship    hitShip;
    private final boolean shipSunk;
    private final boolean playerWon;
    private final boolean playerLost;

    public ShotResult(boolean hit, boolean newStrike,
                      Ship hitShip, boolean shipSunk,
                      boolean playerWon, boolean playerLost) {
        this.hit        = hit;
        this.newStrike  = newStrike;
        this.hitShip    = hitShip;
        this.shipSunk   = shipSunk;
        this.playerWon  = playerWon;
        this.playerLost = playerLost;
    }

    public boolean isHit()        { return hit;        }
    public boolean isNewStrike()  { return newStrike;  }
    public Ship    getHitShip()   { return hitShip;    }
    public boolean isShipSunk()   { return shipSunk;   }
    public boolean isPlayerWon()  { return playerWon;  }
    public boolean isPlayerLost() { return playerLost; }
}