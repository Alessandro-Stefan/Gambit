package it.bingus.gambit.pairing;

public record OpponentPair(long playerA, long playerB) {
    public OpponentPair {
        if (playerA == playerB) 
            throw new IllegalArgumentException("The Ids must be different");

        if (playerA > playerB) {
            long x = playerA;
            playerA = playerB;
            playerB = x;
        }
    }
}
