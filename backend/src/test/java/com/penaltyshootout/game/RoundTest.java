package com.penaltyshootout.game;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class RoundTest {

    @Test
    void sameZoneIsSaved() {
        assertFalse(new Round(1, Zone.TOP_LEFT, Zone.TOP_LEFT).isGoal());
    }

    @Test
    void differentZoneIsAGoal() {
        assertTrue(new Round(1, Zone.TOP_LEFT, Zone.BOTTOM_RIGHT).isGoal());
    }

    @Test
    void lateShooterShootsAtCenter() {
        assertFalse(new Round(1, null, Zone.CENTER).isGoal());
        assertTrue(new Round(1, null, Zone.TOP_LEFT).isGoal());
    }

    @Test
    void lateKeeperStaysInCenter() {
        assertFalse(new Round(1, Zone.CENTER, null).isGoal());
        assertTrue(new Round(1, Zone.TOP_LEFT, null).isGoal());
    }

    @Test
    void bothLateIsSaved() {
        assertFalse(new Round(1, null, null).isGoal());
    }
}