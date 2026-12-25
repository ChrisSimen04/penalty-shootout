package com.penaltyshootout.game;

import java.util.ArrayList;
import java.util.List;

public class Match {

    private static final int KICKS_EACH = 5;
    private static final int TIMEOUTS_TO_CANCEL = 3;

    private final Player firstShooter;
    private final List<Round> rounds = new ArrayList<>();

    public Match(Player firstShooter) {
        this.firstShooter = firstShooter;
    }

    public void playRound(Zone shot, Zone dive) {
        if (isFinished()) {
            throw new IllegalStateException("The match is over");
        }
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

    public boolean isFinished() {
        return hasWon(Player.A) || hasWon(Player.B) || isCancelled();
    }

    public boolean isCancelled() {
        int played = rounds.size();
        if (hasWon(Player.A) || hasWon(Player.B) || played < TIMEOUTS_TO_CANCEL) {
            return false;
        }
        for (Round round : rounds.subList(played - TIMEOUTS_TO_CANCEL, played)) {
            if (!round.bothTimedOut()) {
                return false;
            }
        }
        return true;
    }

    public boolean hasWon(Player player) {
        int lead = score(player) - score(player.other());
        return lead > kicksLeft(player.other());
    }

    private Player shooterOf(int roundNumber) {
        return roundNumber % 2 == 1 ? firstShooter : firstShooter.other();
    }

    private int kicksLeft(Player player) {
        int mostKicks = Math.max(kicksTaken(Player.A), kicksTaken(Player.B));
        int kicksDue = Math.max(KICKS_EACH, mostKicks);
        return kicksDue - kicksTaken(player);
    }

    private int kicksTaken(Player player) {
        int kicks = 0;
        for (Round round : rounds) {
            if (shooterOf(round.roundNumber()) == player) {
                kicks++;
            }
        }
        return kicks;
    }
}