package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг үр дүн")
    void multiplyNegativeResult() {
        assertEquals(-21, calc.multiply(-3, 7));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тоо эерэг үр дүнтэй")
    void multiplyTwoNegativesReturnsPositive() {
        assertEquals(21, calc.multiply(-3, -7));
    }

    @Test
    @DisplayName("divide: хуваагдах тохиолдол")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг үр дүнг тэг рүү таслах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: -1 хуваарь нь тэмдгийг солино")
    void divideByNegativeOneReversesSign() {
        assertEquals(-7, calc.divide(7, -1));
    }

    @Test
    @DisplayName("divide: 1 хуваарь нь хүртвэрийг хэвээр буцаана")
    void divideByOneReturnsDividend() {
        assertEquals(7, calc.divide(7, 1));
    }

    @Test
    @DisplayName("divide: int мужийн хэтрэлт Java-ийн дүрмийг дагана")
    void divideMinimumIntegerByNegativeOneReturnsMinimumInteger() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад exception шидэх")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(7, 0));
    }

    @Test
    @DisplayName("percentOf: бутархай хувийг хадгалах")
    void percentOfReturnsFractionalPercentage() {
        assertEquals(12.5, calc.percentOf(1, 8));
    }

    @Test
    @DisplayName("percentOf: хүртвэр тэг үед тэг буцаах")
    void percentOfReturnsZeroForZeroNumerator() {
        assertEquals(0.0, calc.percentOf(0, 8));
    }

    @Test
    @DisplayName("percentOf: сөрөг хувийг хадгалах")
    void percentOfReturnsNegativePercentage() {
        assertEquals(-12.5, calc.percentOf(-1, 8));
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг үед тэг буцаах")
    void percentOfReturnsZeroForZeroDenominator() {
        assertEquals(0.0, calc.percentOf(7, 0));
    }
}
