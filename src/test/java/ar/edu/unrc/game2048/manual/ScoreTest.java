package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.unrc.game2048.Score;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ScoreTest {

    @ParameterizedTest(name = "Score negativo {0} lanza IllegalArgumentException")
    @ValueSource(ints = {-1, -4, -2048})
    public void negativeScoreThrowsTest(int negative) {
        assertThrows(IllegalArgumentException.class, () -> new Score(negative));
    }
}
