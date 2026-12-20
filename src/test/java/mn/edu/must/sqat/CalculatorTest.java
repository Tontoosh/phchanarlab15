package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @ParameterizedTest
    @CsvSource({"3, 4, 12", "0, 8, 0", "-3, 4, -12"})
    void multiplyBySignAndZero(int a, int b, int expected) {
        assertEquals(expected, calc.multiply(a, b));
    }

    @ParameterizedTest
    @CsvSource({"10, 2, 5", "-7, 2, -3", "7, -2, -3", "-7, -2, 3", "0, 2, 0"})
    void divideTruncatesTowardZero(int a, int b, int expected) {
        assertEquals(expected, calc.divide(a, b));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }

    @ParameterizedTest
    @CsvSource({"1, 8, 12.5", "10, 0, 0.0", "-1, 8, -12.5", "2147483647, 2147483647, 100.0"})
    void percentOfUsesFloatingPoint(int a, int b, double expected) {
        assertEquals(expected, calc.percentOf(a, b));
    }
}
