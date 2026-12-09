package it.bingus.gambit.pairing;

public record StandingEntry (long playerId, int wins, int byeCount, int seed) {
    public StandingEntry {
        if (wins < 0)
            throw new IllegalArgumentException("wins parameter cannot have negative values");

        if (byeCount < 0)
            throw new IllegalArgumentException("byeCount parameter cannot have negative values");

        if (seed <= 0)
            throw new IllegalArgumentException("seed parameter cannot have zero or negative value");
    }
}
