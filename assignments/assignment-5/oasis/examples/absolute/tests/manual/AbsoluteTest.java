package manual;

import static org.junit.Assert.assertTrue;

import absolute.Absolute;
import org.junit.Test;

public class AbsoluteTest {

    @Test
    public void testAbsMinValueOverflow() {
        int result = Absolute.abs(Integer.MIN_VALUE);
        assertTrue(
            "Expected non-negative result for Integer.MIN_VALUE, got " + result,
            result >= 0
        );
    }
}
