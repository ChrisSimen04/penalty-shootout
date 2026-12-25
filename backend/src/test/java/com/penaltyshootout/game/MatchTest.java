package com.penaltyshootout.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MatchTest {

    private final Match match = new Match(Player.B);

    private void goal() {
        match.playRound(Zone.TOP_LEFT, Zone.CENTER);
    }

    private void save() {
        match.playRound(Zone.CENTER, Zone.CENTER);
    }

    @Test
    void playersTakeTurns() {
        assertEquals(Player.B, match.nextShooter());
        goal();
        assertEquals(Player.A, match.nextShooter());
        goal();
        assertEquals(Player.B, match.nextShooter());
    }

    @Test
    void onlyGoalsCountForTheShooter() {
        goal(); // B scores
        save(); // A is saved
        goal(); // B scores

        assertEquals(2, match.score(Player.B));
        assertEquals(0, match.score(Player.A));
    }
}