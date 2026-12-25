package com.penaltyshootout.game;

/** One kick. A null zone means that player ran out of time. */
public record Round(int roundNumber, Zone shotZone, Zone diveZone) {

    public boolean isGoal() {
        Zone shot = shotZone == null ? Zone.CENTER : shotZone;
        Zone dive = diveZone == null ? Zone.CENTER : diveZone;
        return shot != dive;
    }           
    public boolean bothTimedOut() {
    return shotZone == null && diveZone == null;
    }
}
