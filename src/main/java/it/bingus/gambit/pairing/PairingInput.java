package it.bingus.gambit.pairing;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public record PairingInput(List<StandingEntry> standings, Set<OpponentPair> alreadyPlayed, int swissRound) {
    public PairingInput{
       if (standings.size() < 2)
            throw new IllegalArgumentException("Invalid number players");

       if (swissRound < 1)
            throw new IllegalArgumentException("Swiss round value must be at least 1");

       List<Long> x = Collections.emptyList();
       for (StandingEntry player: standings) {
        x.contains(player.playerId()) ? throw new IllegalArgumentException("The player list must not have duplicate playerIDs") :
         x.add(player.playerId());
       }
    }
}
