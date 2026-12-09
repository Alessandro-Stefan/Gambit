package it.bingus.gambit.pairing;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class StandingEntryTest {

    @Test
    void declineNegativeWins() {
        long id = 1;
        int wins = -1;
        int byeCount = 0;
        int seed = 1;

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new StandingEntry(id, wins, byeCount, seed));
    }

    @Test
    void declineNegativeByeCounts() {
        long id = 1;
        int wins = 0;
        int byeCount = -1;
        int seed = 1;

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new StandingEntry(id, wins, byeCount, seed));
    }

    @Test
    void declineZeroSeed() {
        long id = 1;
        int wins = 0;
        int byeCount = 0;
        int seed = 0;

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new StandingEntry(id, wins, byeCount, seed));
    }
}
