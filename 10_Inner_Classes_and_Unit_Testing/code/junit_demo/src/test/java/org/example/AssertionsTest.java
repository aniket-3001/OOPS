package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;

class AssertionsTest {
    @Test void equalsNeedsEqualsMethod() {
        Sum mySum = new Sum(1, 1);
        mySum.incr();
        assertEquals(new Sum(2, 2), mySum);            // works because Sum overrides equals()
        assertNotEquals(new Sum(3, 3), mySum);
    }
    @Test void failureMessageUsesToString() {
        Sum mySum = new Sum(1, 1); mySum.incr();
        org.opentest4j.AssertionFailedError e = assertThrows(org.opentest4j.AssertionFailedError.class, () -> assertEquals(new Sum(3, 3), mySum));
        assertTrue(e.getMessage().contains("(3,3)") && e.getMessage().contains("(2,2)"));   // readable thanks to toString()
    }
    @Test void booleans() { assertTrue(5 > 3); assertFalse("a".isEmpty() ); }
    @Test void nulls() { assertNull(null); assertNotNull("x"); }
    @Test void sameVersusEquals() {
        String a = new String("hi"), b = new String("hi");
        assertEquals(a, b);                              // equals()
        assertNotSame(a, b);                             // == on references
        assertSame(a, a);
    }
    @Test void message() { assertEquals(4, 2 + 2, "arithmetic should work"); }          // message is the LAST argument in JUnit 5
    @Test void manyAssertionsAllReported() {
        assertAll("list", () -> assertEquals(3, List.of(1, 2, 3).size()), () -> assertTrue(List.of(1).contains(1)));
    }
    @Test void timeout() { assertTimeout(Duration.ofSeconds(2), () -> Thread.sleep(10)); }
    @Test void exceptionIsExpected() {
        Factorial f = new Factorial();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> f.factorial(-5));
        assertEquals("Factorial is not defined for negative numbers.", e.getMessage());
    }
    @Test void factorialValues() { Factorial f = new Factorial(); assertEquals(1, f.factorial(0)); assertEquals(120, f.factorial(5)); }
    @Test void myLength() {                              // Practice question: test myLength()
        String str = "CSE201";
        assertEquals(str.length(), new MyString(str).myLength());
    }

}
