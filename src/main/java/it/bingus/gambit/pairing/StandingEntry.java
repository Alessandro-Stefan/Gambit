package it.bingus.gambit.pairing;

import java.util.Comparator;

public record StandingEntry(long playerId, int wins, int byeCount, int elo) {
    public StandingEntry {
        if (wins < 0)
            throw new IllegalArgumentException("wins parameter cannot have negative values");

        if (byeCount < 0)
            throw new IllegalArgumentException("byeCount parameter cannot have negative values");

        if (elo < 0)
            throw new IllegalArgumentException("elo parameter cannot have negative value");
    }

    static final Comparator<StandingEntry> CANONICAL_ORDER = Comparator.comparingInt(StandingEntry::wins)
            .thenComparingInt(StandingEntry::elo).reversed()
            .thenComparingLong(StandingEntry::playerId);
}
