package it.bingus.gambit.pairing;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class PairingInputTest {

    @Test
    void rejectsInvalidNumberPlayers() {
       StandingEntry player = new StandingEntry(1, 0, 0, 1);
       OpponentPair pair = new OpponentPair(1, 2); 

        assertThatIllegalArgumentException().isThrownBy(() -> new PairingInput(List.of(player), Set.of(pair), 1)).withMessageContaining("Invalid");
    }

    @Test
    void rejectsEmptyPlayersList() {
       List<StandingEntry> players = Collections.emptyList();
       OpponentPair pair = new OpponentPair(1, 2);

        assertThatIllegalArgumentException().isThrownBy(() -> new PairingInput(players, Set.of(pair), 1)).withMessageContaining("Invalid");
    }

    @Test
    void  rejectsDuplicatePlayer() {
       StandingEntry player1 = new StandingEntry(1, 0, 0, 1);
       StandingEntry player2 = new StandingEntry(1, 0, 0, 1);
       OpponentPair pair = new OpponentPair(1, 2);
       
       assertThatIllegalArgumentException().isThrownBy(() -> new PairingInput(List.of(player1, player2), Set.of(pair), 1)).withMessageContaining("player");
    }

    @Test
    void rejectsZeroSwiss() {
       StandingEntry player1 = new StandingEntry(1, 0, 0, 1);
       StandingEntry player2 = new StandingEntry(12, 0, 0, 1);
       OpponentPair pair = new OpponentPair(1, 2); 

        assertThatIllegalArgumentException().isThrownBy(() -> new PairingInput(List.of(player1, player2), Set.of(pair), 0)).withMessageContaining("Swiss");
    }

    @Test
    void rejectsNegativeSwiss() {
       StandingEntry player1 = new StandingEntry(1, 0, 0, 1);
       StandingEntry player2 = new StandingEntry(12, 0, 0, 1);
       OpponentPair pair = new OpponentPair(1, 2); 

        assertThatIllegalArgumentException().isThrownBy(() -> new PairingInput(List.of(player1, player2), Set.of(pair), -1)).withMessageContaining("Swiss");
    }
}
