package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // normal case: two positive numbers
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // negative numbers and zero
    @ParameterizedTest
    @CsvSource({
            "-2, -3, -5",
            "-2, 5, 3",
            "2, -5, -3",
            "7, 0, 7",
            "0, 7, 7",
            "0, 0, 0"
    })
    void addWorksWithNegativeNumbersAndZero(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // decimals, 0.1 + 0.2 is not exactly 0.3 so we need the delta
    @Test
    void addWorksWithDecimalNumbers() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
        assertEquals(4.0, calculator.add(1.5, 2.5), DELTA);
    }

    // order matters, 5 - 3 is not 3 - 5
    @Test
    void subtractReturnsFirstMinusSecond() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.subtract(3.0, 5.0), DELTA);
    }

    // negative numbers, zero and decimals
    @ParameterizedTest
    @CsvSource({
            "-3, -5, 2",
            "-3, 5, -8",
            "3, -5, 8",
            "0, 4, -4",
            "4, 0, 4",
            "4, 4, 0",
            "2.5, 0.5, 2"
    })
    void subtractWorksWithNegativeNumbersZeroAndDecimals(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // normal case: two positive numbers
    @Test
    void multiplyReturnsProductOfTwoPositiveNumbers() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0), DELTA);
    }

    // check the signs, minus times minus is plus
    @ParameterizedTest
    @CsvSource({
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12"
    })
    void multiplyHandlesSigns(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // zero and one are special numbers
    @ParameterizedTest
    @CsvSource({
            "5, 0, 0",
            "0, 5, 0",
            "-5, 0, 0",
            "5, 1, 5",
            "1, 5, 5"
    })
    void multiplyWithZeroAndOne(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // decimals, the result can be smaller than both numbers
    @Test
    void multiplyWorksWithDecimalNumbers() {
        assertEquals(10.0, calculator.multiply(2.5, 4.0), DELTA);
        assertEquals(0.25, calculator.multiply(0.5, 0.5), DELTA);
    }

    // normal cases, negative numbers, decimals and 0 divided by a number
    @ParameterizedTest
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "9, -3, -3",
            "-9, -3, 3",
            "1, 0.5, 2",
            "0, 5, 0",
            "5, 1, 5"
    })
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // order matters, 2 / 10 is not 10 / 2
    @Test
    void divideUsesFirstArgumentAsDividend() {
        assertEquals(0.2, calculator.divide(2.0, 10.0), DELTA);
    }

    // dividing by zero has no result so it should throw
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // negative number divided by zero should throw too
    @Test
    void divideNegativeNumberByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(-5, 0));
    }

    // 0 / 0 is undefined so it should throw
    @Test
    void divideZeroByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // normal cases, also negative base with odd and even exponent
    @ParameterizedTest
    @CsvSource({
            "2, 3, 8",
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0",
            "5, 1, 5",
            "1, 100, 1"
    })
    void powerWithPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // any number to the power 0 is 1
    @ParameterizedTest
    @CsvSource({
            "5, 0, 1",
            "-3, 0, 1",
            "2.5, 0, 1"
    })
    void powerWithExponentZeroReturnsOne(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // negative exponent, 2 to the -2 is 1 / 4
    @ParameterizedTest
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5",
            "-2, -2, 0.25",
            "4, -1, 0.25"
    })
    void powerWithNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // 0 to a negative power is 1 / 0 so it should throw
    @Test
    void powerZeroToNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -5));
    }

    // normal cases, also a decimal and a number without a nice root
    @ParameterizedTest
    @CsvSource({
            "16, 4",
            "25, 5",
            "2, 1.4142135623730951",
            "0.25, 0.5",
            "1, 1"
    })
    void sqrtReturnsSquareRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // 0 is the border between valid and negative numbers
    @Test
    void sqrtOfZeroIsZero() {
        assertEquals(0.0, calculator.sqrt(0), DELTA);
    }

    // negative number has no real square root so it should throw
    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
    }

    // a negative number close to 0 is still negative
    @Test
    void sqrtOfSmallNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-0.0001));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
    }

    // normal cases and small numbers, 0! and 1! are both 1
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "3, 6",
            "5, 120",
            "10, 3628800"
    })
    void factorialReturnsProduct(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // 20! is the biggest one that still fits in a long
    @Test
    void factorialOf20FitsInLong() {
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    // 21! is too big for a long so it should throw ArithmeticException
    @Test
    void factorialOf21ThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }

    // much bigger numbers should throw too
    @Test
    void factorialOfVeryLargeNumberThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(25));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }

    // factorial of a negative number does not exist so it should throw
    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-10));
    }
}
