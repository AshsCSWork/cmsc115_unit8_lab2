

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberProgramTest {

    @Test
    void testTypicalArray() {
        assertEquals(9, NumberProgram.findResult(new int[]{3, 7, 2, 9, 4}));
    }

    @Test
    void testLargestAtStart() {
        assertEquals(10, NumberProgram.findResult(new int[]{10, 1, 5}));
    }

    @Test
    void testLargestAtEnd() {
        assertEquals(8, NumberProgram.findResult(new int[]{1, 2, 8}));
    }

    @Test
    void testAllNegative() {
        assertEquals(-2, NumberProgram.findResult(new int[]{-5, -2, -9}));
    }

    @Test
    void testSingleElement() {
        assertEquals(42, NumberProgram.findResult(new int[]{42}));
    }

    @Test
    void testDuplicates() {
        assertEquals(5, NumberProgram.findResult(new int[]{5, 5, 1}));
    }

    @Test
    void testEmptyArray() {
        assertEquals(Integer.MIN_VALUE, NumberProgram.findResult(new int[]{}));
    }
}