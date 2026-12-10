package it.bingus.gambit.pairing;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

public class OpponentPairTest{

    @Test
    void invalidPlayersIds() {
        long playerA = 1;
        long playerB = 1;

        assertThatIllegalArgumentException().isThrownBy(() -> new OpponentPair(playerA, playerB));
    }
}
