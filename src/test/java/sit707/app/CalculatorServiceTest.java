package sit707.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void testAddition() {
        assertEquals(5, service.add(2, 3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(2, service.subtract(5, 3));
    }

    @Test
    public void testMultiplicationFailingTest() {
        assertEquals(20, service.multiply(4, 4));
    }

    @Test
    public void testDivision() {
        assertEquals(2.0, service.divide(10, 5));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.divide(10, 0);
        });
    }
}