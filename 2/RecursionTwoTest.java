package excersises;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecursionTwoTest {

    @Test
    void testReverseEvenArray() {
        int[] input = {1, 3, 5, 7, 9, 13};
        int[] expected = {13, 9, 7, 5, 3, 1};

        int[] result = RecursionTwo.reverseArr(input, 0, input.length - 1);

        assertArrayEquals(expected, result);
    }

    @Test
    void testReverseOddArray() {
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {5, 4, 3, 2, 1};

        int[] result = RecursionTwo.reverseArr(input, 0, input.length - 1);

        assertArrayEquals(expected, result);
    }

    @Test
    void testReverseSingleElement() {
        int[] input = {10};
        int[] expected = {10};

        int[] result = RecursionTwo.reverseArr(input, 0, input.length - 1);

        assertArrayEquals(expected, result);
    }
}