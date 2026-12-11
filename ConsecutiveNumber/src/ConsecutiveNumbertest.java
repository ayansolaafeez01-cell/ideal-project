import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ConsecutiveNumbertest {

    @Test
    public void testLongestConsecutiveNumbers() {
        ConsecutiveNumber consecutive = new ConsecutiveNumber();

        int[] numbers = {1, 2, 5, 6, 7};

        int result = consecutive.longestConsecutive(numbers);

        assertEquals(3, result);
    }
}