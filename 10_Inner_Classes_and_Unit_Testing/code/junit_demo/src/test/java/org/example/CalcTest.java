package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalcTest {
    private Calc calc;

    @BeforeAll static void beforeAll() { /* runs once before all tests of the class (must be static) */ }
    @BeforeEach void setUp() { calc = new Calc(); }          // runs before EACH test: a fresh object every time
    @AfterEach void tearDown() { calc = null; }
    @AfterAll static void afterAll() { /* once after all tests (static) */ }

    @Test void squareOfPositive() { assertEquals(9, calc.square(3)); }
    @Test void squareOfNegative() { assertEquals(16, calc.square(-4)); }
    @Test void squareOfEleven() { assertEquals(121, calc.square(11)); }

    @ParameterizedTest(name = "square({0}) = {1}")
    @CsvSource({"0,0", "1,1", "-2,4", "12,144"})
    void squareTable(int input, int expected) { assertEquals(expected, calc.square(input)); }

    @Test void countACountsBothCases() {
        assertEquals(2, calc.countA("Anchorage"));    // A and a
        assertEquals(4, calc.countA("ALABAMA"));
        assertEquals(3, calc.countA("aajfihah"));
    }
    @Test void countAEdgeCases() {
        assertEquals(0, calc.countA(""));
        assertThrows(NullPointerException.class, () -> calc.countA(null));
    }

    /** The values printed in the tutorial: 12, 16, 121 and 11, 4, 9. Which of them are really correct? */
    @Test void tutorialExpectedValuesDocumented() {
        assertNotEquals(12, calc.square(3));          // 3*3 = 9, so the tutorial's expected 12 FAILS
        assertEquals(16, calc.square(-4));            // passes
        assertEquals(121, calc.square(11));           // passes
        assertNotEquals(11, calc.countA("Anchorage")); // really 2: expected 11 FAILS
        assertEquals(4, calc.countA("ALABAMA"));       // passes
        assertNotEquals(9, calc.countA("aajfihah"));   // really 3: expected 9 FAILS
    }
}
