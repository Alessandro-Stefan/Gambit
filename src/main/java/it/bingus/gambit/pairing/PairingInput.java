package it.bingus.gambit.pairing;

import java.util.List;
import java.util.Set;

public record PairingInput(
    List<StandingEntry> standings,
    
    Set<OpponentPair> alreadyPlayed,

    int swissRound
) {}
