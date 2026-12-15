package it.bingus.gambit.pairing;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OpponentPairTest{

    @Test
    void invalidPlayersIds() {
        long playerA = 1;
        long playerB = 1;

        assertThatIllegalArgumentException().isThrownBy(() -> new OpponentPair(playerA, playerB));
    }

     // 1. In ordine: la coppia resta com'è
    @Test
    void keepsOrderedPlayers() {
        OpponentPair pair = new OpponentPair(1, 2);

        assertThat(pair.playerA()).isEqualTo(1);
        assertThat(pair.playerB()).isEqualTo(2);
    }

    // 2. Invertiti: il costruttore riordina, ed è la stessa coppia di quella in ordine
    @Test
    void normalizesInvertedPlayers() {
        OpponentPair ordered = new OpponentPair(1, 2);
        OpponentPair inverted = new OpponentPair(2, 1);

        // lo scambio è avvenuto
        assertThat(inverted.playerA()).isEqualTo(1);
        assertThat(inverted.playerB()).isEqualTo(2);

        // equals e hashCode coerenti: è ciò che usa HashSet
        assertThat(inverted).isEqualTo(ordered);
        assertThat(inverted.hashCode()).isEqualTo(ordered.hashCode());
    }

    // 11. Caso reale: il loader costruisce lo storico, pair() chiede se c'è un rematch
    @Test
    void detectsRematchInHistoryRegardlessOfOrder() {
        Set<OpponentPair> alreadyPlayed = new HashSet<>();

        // round 1: 1 è player_a_id, 2 è player_b_id
        alreadyPlayed.add(new OpponentPair(1, 2));
        // round 3: rematch inevitabile (D5), stavolta 2 è player_a_id
        alreadyPlayed.add(new OpponentPair(2, 1));

        StandingEntry player1 = new StandingEntry(1, 1, 0, 1);
        StandingEntry player2 = new StandingEntry(2, 1, 0, 2);
        StandingEntry player3 = new StandingEntry(3, 1, 0, 3);
        PairingInput input = new PairingInput(List.of(player1, player2, player3), alreadyPlayed, 4);

        // la stessa coppia non è contata due volte
        assertThat(input.alreadyPlayed()).hasSize(1);
        // riconosciuta in entrambi gli ordini
        assertThat(input.alreadyPlayed()).contains(new OpponentPair(2, 1));
        assertThat(input.alreadyPlayed()).contains(new OpponentPair(1, 2));
        // controllo che deve poter fallire: una coppia mai giocata non c'è
        assertThat(input.alreadyPlayed()).doesNotContain(new OpponentPair(2, 3));
    }
}
