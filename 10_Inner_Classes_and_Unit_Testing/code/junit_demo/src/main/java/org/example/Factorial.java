package org.example;

public class Factorial {
    /** n! for n >= 0; throws IllegalArgumentException for negative n. Overflows int above 12!. */
    public int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }
}
