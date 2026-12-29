package it.bingus.gambit.pairing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.List;

class StandingEntryTest {

    @ParameterizedTest(name = "{0} = {1} -> declined")
    @CsvSource({
            "wins,     -1",
            "byeCount, -1",
            "elo,     -1",
    })
    void rejectsInvalidField(String field, int value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> entryWith(field, value))
                .withMessageContaining(field);
    }

    @Test
    void acceptsLowestValidValues() {
        StandingEntry entry = new StandingEntry(1L, 0, 0, 0);

        assertThat(entry.wins()).isZero();
        assertThat(entry.byeCount()).isZero();
        assertThat(entry.elo()).isEqualTo(0);
    }

    @Test
    void ordersRecordsCanonically() {
        StandingEntry player7 = new StandingEntry(7L, 1, 0, 1800);
        StandingEntry player4 = new StandingEntry(4L, 2, 0, 1500);
        StandingEntry player9 = new StandingEntry(9L, 2, 0, 1600);
        StandingEntry player2 = new StandingEntry(2L, 1, 0, 1800);

        List<StandingEntry> list = new ArrayList<>(List.of(player7, player4, player9, player2));

        list.sort(StandingEntry.CANONICAL_ORDER);

        assertThat(list).containsExactly(player9, player4, player2, player7);
    }

    private static StandingEntry entryWith(String field, int value) {
        return switch (field) {
            case "wins" -> new StandingEntry(1L, value, 0, 1);
            case "byeCount" -> new StandingEntry(1L, 0, value, 1);
            case "elo" -> new StandingEntry(1L, 0, 0, value);
            default -> throw new IllegalStateException("field unknown: " + field);
        };
    }
}
