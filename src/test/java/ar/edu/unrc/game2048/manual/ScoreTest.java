package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.unrc.game2048.model.Score;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ScoreTest {

    @ParameterizedTest(name = "negative score: {0}")
    @ValueSource(ints = {-1, -4, -2048})
    void rejectsNegativeInitialScore(int negativeScore) {
        assertThrows(IllegalArgumentException.class, () -> new Score(negativeScore));
    }

    @ParameterizedTest(name = "non-positive increment: {0}")
    @ValueSource(ints = {-1, -4, -2048, 0})
    void rejectsNonPositiveIncrement(int increment) {
        int initialValue = 0;
        Score score = new Score(initialValue);

        assertThrows(IllegalArgumentException.class, () -> score.increaseScore(increment));
    }
}
