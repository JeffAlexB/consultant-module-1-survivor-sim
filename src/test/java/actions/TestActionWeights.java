package actions;

import org.junit.jupiter.api.Test;
import com.jeffalexb.exceptions.InvalidAttributeWeightsException;
import com.jeffalexb.model.ActionWeights;

import static org.junit.jupiter.api.Assertions.*;

public class TestActionWeights {
    @Test
    void testWeights_sumExactlyOne() {
        ActionWeights weight = new ActionWeights(0.1, 0.2, 0.2,
                0.1, 0.1, 0.1, 0.2);
        assertEquals(1.0, weight.sum());
    }

    @Test
    void testWeights_ThrowsErrorSumGreaterThanOne() {
        assertThrows(InvalidAttributeWeightsException.class, () ->
                new ActionWeights(0.1, 0.2, 0.2,
                        0.1, 0.1, 0.3, 0.2) // sum 1.2
        );
    }

    @Test
    void testWeights_ThrowsWhenSumLessThanOne() {
        assertThrows(InvalidAttributeWeightsException.class, () ->
                new ActionWeights(0.1, 0.2, 0.1,
                        0.1, 0.1, 0.1, 0.1) // sum 0.8
        );
    }

    @Test
    void testWeights_ThrowsWhenAnyNegative() {
        assertThrows(InvalidAttributeWeightsException.class, () ->
                new ActionWeights(-0.1, 0.2, 0.2,
                        0.1, 0.1, 0.1, 0.2)
        );
    }
}
