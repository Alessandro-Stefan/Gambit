package it.bingus.gambit.pairing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class StandingEntryTest {

    @ParameterizedTest(name = "{0} = {1} -> declined")
    @CsvSource({
        "wins,     -1",
        "byeCount, -1",
        "seed,      0",
        "seed,     -1",
    })
    void rejectsInvalidField(String field, int value) {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> entryWith(field, value))
            .withMessageContaining(field);
    }

    @Test
    void acceptsLowestValidValues() {
        StandingEntry entry = new StandingEntry(1L, 0, 0, 1);

        assertThat(entry.wins()).isZero();
        assertThat(entry.byeCount()).isZero();
        assertThat(entry.seed()).isEqualTo(1);
    }

    private static StandingEntry entryWith(String field, int value) {
        return switch (field) {
            case "wins"     -> new StandingEntry(1L, value, 0, 1);
            case "byeCount" -> new StandingEntry(1L, 0, value, 1);
            case "seed"     -> new StandingEntry(1L, 0, 0, value);
            default -> throw new IllegalStateException("field unknown: " + field);
        };
    }
}
