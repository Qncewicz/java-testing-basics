package pl.kuncewicz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void shouldAddTwoNumbers() {
        assertThat(calculator.add(2, 3)).isEqualTo(5);
    }

    @Test
    void shouldSubtractTwoNumbers() {
        assertThat(calculator.subtract(5, 2)).isEqualTo(3);
    }

    @Test
    void shouldDivideTwoNumbers() {
        assertThat(calculator.divide(10, 5)).isEqualTo(2);
    }

    @Test
    void shouldReturnIntegerResultWhenDivisionIsNotExact() {
        assertThat(calculator.divide(10, 3)).isEqualTo(3);
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        assertThatThrownBy(() -> calculator.divide(5, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nie można dzielić przez zero");
    }
}