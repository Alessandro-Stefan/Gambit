package it.bingus.gambit.pairing;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public record PairingInput(List<StandingEntry> standings, Set<OpponentPair> alreadyPlayed, int swissRound) {
    public PairingInput{
          Objects.requireNonNull(standings, "standings must not be null");
          Objects.requireNonNull(alreadyPlayed, "alreadyPlayed must not be null");

          standings = List.copyOf(standings);
          alreadyPlayed = Set.copyOf(alreadyPlayed);

          if (standings.size() < 2)
               throw new IllegalArgumentException("Invalid number players");

          if (swissRound < 1)
               throw new IllegalArgumentException("Swiss round value must be at least 1");

          Set<Long> x = HashSet.newHashSet(standings.size());

          for (StandingEntry player: standings) {
               long id = player.playerId();
               if (!x.add(id)) {
                    throw new IllegalArgumentException("Duplicate playerIDs in standings: " + id);
               }
          }
    }
}
