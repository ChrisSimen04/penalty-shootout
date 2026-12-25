package com.penaltyshootout.game;

public enum Player {
    A,B;

    public Player other(){
        return this == A ? B : A;
    }   
}
