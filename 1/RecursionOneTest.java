package excersises;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecursionOneTest {

    @Test
    void testRecursionAkel() {
        char result = RecursionOne.recursion("akel");
        assertEquals('a', result);
    }

    @Test
    void testRecursionUnsorted() {
        char result = RecursionOne.recursion("zapato");
        assertEquals('a', result);
    }

    @Test
    void testRecursionSingleChar() {
        assertEquals('x', RecursionOne.recursion("x"));
    }
}