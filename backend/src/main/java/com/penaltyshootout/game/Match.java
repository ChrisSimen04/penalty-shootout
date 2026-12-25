package com.penaltyshootout.game;

import java.util.ArrayList;
import java.util.List;

public class Match {

    private final Player firstShooter;
    private final List<Round> rounds = new ArrayList<>();

    public Match(Player firstShooter) {
        this.firstShooter = firstShooter;
    }

    public void playRound(Zone shot, Zone dive) {
        rounds.add(new Round(rounds.size() + 1, shot, dive));
    }

    public Player nextShooter() {
        return shooterOf(rounds.size() + 1);
    }

    public int score(Player player) {
        int goals = 0;
        for (Round round : rounds) {
            if (round.isGoal() && shooterOf(round.roundNumber()) == player) {
                goals++;
            }
        }
        return goals;
    }
    
    private Player shooterOf(int roundNumber) {
        return roundNumber % 2 == 1 ? firstShooter : firstShooter.other();
    }
}