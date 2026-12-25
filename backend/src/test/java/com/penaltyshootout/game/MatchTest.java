package com.penaltyshootout.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class MatchTest {

    private final Match match = new Match(Player.B);

    private void goal() {
        match.playRound(Zone.TOP_LEFT, Zone.CENTER);
    }

    private void save() {
        match.playRound(Zone.CENTER, Zone.CENTER);
    }

    private void bothTimeOut() {
        match.playRound(null, null);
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

    @Test
    void endsOnceTheOpponentCannotCatchUp() {
        goal(); goal(); // B 1, A 1
        goal(); save(); // B 2, A 1
        goal(); save(); // B 3, A 1
        save();         // A has 2 kicks left
        assertFalse(match.isFinished());

        save();         // A has 1 kick left
        assertTrue(match.hasWon(Player.B));
        assertThrows(IllegalStateException.class, this::goal);
    }

    @Test
    void suddenDeathWaitsForBothPlayers() {
        for (int i = 0; i < 10; i++) {
            goal();     // 5-5
        }
        goal();         // B scores
        assertFalse(match.isFinished());

        save();         // A misses
        assertTrue(match.hasWon(Player.B));
    }

    @Test
    void cancelsAfterThreeDoubleTimeoutsInARow() {
        bothTimeOut();
        bothTimeOut();
        assertFalse(match.isCancelled());

        bothTimeOut();
        assertTrue(match.isCancelled());
        assertThrows(IllegalStateException.class, this::goal);
    }

    @Test
    void aRealKickResetsTheTimeoutCount() {
        bothTimeOut();
        bothTimeOut();
        goal();
        bothTimeOut();
        bothTimeOut();
        assertFalse(match.isCancelled());
    }
}