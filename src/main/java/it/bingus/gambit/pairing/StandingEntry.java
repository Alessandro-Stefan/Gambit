package it.bingus.gambit.pairing;

public record StandingEntry(
    long playerId,

    int wins,

    int byeCount,

    int seed
) {}
