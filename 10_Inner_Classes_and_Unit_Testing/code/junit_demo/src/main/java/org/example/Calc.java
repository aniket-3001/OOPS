package org.example;

/** The tutorial's class: square(int) and countA(String). */
public class Calc {
    public int square(int num) { return num * num; }

    /** Counts the letters 'a' and 'A'. */
    public int countA(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'A' || s.charAt(i) == 'a') count++;
        }
        return count;
    }
}
