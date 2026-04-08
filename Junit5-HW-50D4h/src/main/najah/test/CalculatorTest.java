package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Disabled;
import main.najah.code.Calculator;

@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {

    Calculator calc;

    @BeforeAll
    static void startAllTests() {
        System.out.println("BeforeAll: starting Calculator tests");
    }

    @AfterAll
    static void finishAllTests() {
        System.out.println("AfterAll: all Calculator tests finished");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("BeforeEach: setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach: test finished");
    }

    @Test
    @Order(1)
    @DisplayName("Add two numbers successfully")
    void testAddTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @Order(2)
    @DisplayName("Add multiple numbers successfully")
    void testAddMultipleNumbers() {
        assertEquals(15, calc.add(1, 2, 3, 4, 5));
    }

    @Test
    @Order(3)
    @DisplayName("Divide two numbers successfully")
    void testDivideValid() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @Order(4)
    @DisplayName("Throw exception when dividing by zero")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    @ParameterizedTest
    @Order(5)
    @CsvSource({
        "0, 1",
        "1, 1",
        "5, 120"
    })
    @DisplayName("Calculate factorial for valid inputs")
    void testFactorialParameterized(int input, int expected) {
        assertEquals(expected, calc.factorial(input));
    }

    @Test
    @Order(6)
    @DisplayName("Throw exception for negative factorial input")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-3));
    }

    @Test
    @Order(7)
    @Timeout(1)
    @DisplayName("Add method should finish within one second")
    void testAddTimeout() {
        assertEquals(6, calc.add(1, 2, 3));
    }
    @Test
    @Order(8)
    @Disabled("Intentional failing test. To fix it, change expected value from 100 to 5.")
    @DisplayName("Disabled failing test example")
    void testIntentionalFail() {
        assertEquals(100, calc.add(2, 3));
    }
}