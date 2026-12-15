package it.bingus.gambit.pairing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PairingInputTest {

    @Test
    void rejectsEmptyPlayersList() {
        List<StandingEntry> players = Collections.emptyList();

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), 1))
            .withMessageContaining("Invalid");
    }

    @Test
    void rejectsSinglePlayer() {
        List<StandingEntry> players = List.of(player(1, 1));

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), 1))
            .withMessageContaining("Invalid");
    }

    @Test
    void acceptsTwoPlayers() {
        List<StandingEntry> players = List.of(player(1, 1), player(2, 2));

        PairingInput input = new PairingInput(players, Set.of(), 1);

        assertThat(input.standings()).hasSize(2);
    }

    // ---------- Id unici ----------

    @Test
    void rejectsDuplicatePlayer() {
        List<StandingEntry> players = List.of(player(1, 1), player(1, 2));

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), 1))
            .withMessageContaining("Duplicate");
    }

    @Test
    void rejectsDuplicatePlayerNotAdjacent() {
        List<StandingEntry> players = List.of(player(7, 1), player(2, 2), player(3, 3), player(7, 4));

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), 1))
            .withMessageContaining("Duplicate")
            .withMessageContaining("7");
    }

    // ---------- Round svizzero ----------

    @ParameterizedTest(name = "swissRound = {0} -> declined")
    @ValueSource(ints = { 0, -1, Integer.MIN_VALUE })
    void rejectsInvalidSwissRound(int swissRound) {
        List<StandingEntry> players = List.of(player(1, 1), player(2, 2));

        assertThatIllegalArgumentException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), swissRound))
            .withMessageContaining("Swiss");
    }

    // ---------- Valori null ----------

    @Test
    void rejectsNullStandings() {
        assertThatNullPointerException()
            .isThrownBy(() -> new PairingInput(null, Set.of(), 1));
    }

    @Test
    void rejectsNullAlreadyPlayed() {
        List<StandingEntry> players = List.of(player(1, 1), player(2, 2));

        assertThatNullPointerException()
            .isThrownBy(() -> new PairingInput(players, null, 1));
    }

    @Test
    void rejectsNullEntryInStandings() {
        List<StandingEntry> players = Arrays.asList(player(1, 1), null, player(2, 2));

        assertThatNullPointerException()
            .isThrownBy(() -> new PairingInput(players, Set.of(), 1));
    }

    // ---------- Input che sembra invalido ma non lo è ----------

    // Livello 0: lo storico può contenere giocatori ritirati (D1), non va validato contro gli attivi
    @Test
    void acceptsHistoryWithWithdrawnPlayer() {
        List<StandingEntry> players = List.of(player(1, 1), player(2, 2));
        // il giocatore 99 si è ritirato dopo aver giocato contro 1
        Set<OpponentPair> alreadyPlayed = Set.of(new OpponentPair(1, 99));

        PairingInput input = new PairingInput(players, alreadyPlayed, 2);

        assertThat(input.alreadyPlayed()).containsExactly(new OpponentPair(1, 99));
    }

    // ---------- Validazione aggirata dopo la costruzione ----------

    // Il record valida la lista che riceve. Se tiene un riferimento alla lista del chiamante,
    // il chiamante può aggiungere un duplicato dopo la validazione.
    @Test
    void isNotAffectedByLaterChangesToCallerList() {
        List<StandingEntry> players = new ArrayList<>();
        players.add(player(1, 1));
        players.add(player(2, 2));

        PairingInput input = new PairingInput(players, Set.of(), 1);
        players.add(player(1, 3)); // duplicato aggiunto dopo i controlli

        assertThat(input.standings()).hasSize(2);
    }

    // ---------- Helper ----------

    // Giocatore con 0 vittorie e 0 bye: qui contano solo id e seed
    private static StandingEntry player(long id, int seed) {
        return new StandingEntry(id, 0, 0, seed);
    }
}
