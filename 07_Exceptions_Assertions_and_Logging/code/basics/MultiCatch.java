import java.util.InputMismatchException;
import java.util.Scanner;

/** Lecture 10: multiple catch blocks, finally, and the scanner-input loop. */
public class MultiCatch {
    public static void main(String[] args) {
        String[] s = {"a", "23", null, "4", "P"};
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            try {
                sum += (s[i].length() > 0) ? Integer.parseInt(s[i]) : 0;
            } catch (NumberFormatException e) {
                System.out.println("i=" + i + " Not an Integer");
            } catch (NullPointerException e) {
                System.out.println("i=" + i + " NULL value found");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("i=" + i + " Index not in range");
            }
        }
        System.out.println("sum = " + sum);

        // the "foolproof" input loop from the lecture, fed from a string instead of the keyboard
        Scanner sc = new Scanner("abc\n42\n");
        boolean done = false;
        while (!done) {
            try {
                int num = sc.nextInt();                        // exception point
                System.out.println("read " + num);
                done = true;
            } catch (InputMismatchException inp) {
                System.out.println("Wrong input: try again");
                sc.next();                                      // discard the bad token (needed when ONE Scanner is reused: otherwise the same token is re-read forever)
            } finally {
                System.out.println("Always executed");
            }
        }

        // multi-catch with |, for unrelated exception types that are handled the same way
        try { Object o = "x"; Integer n = (Integer) o; }
        catch (ClassCastException | NullPointerException e) { System.out.println("multi-catch: " + e.getClass().getSimpleName()); }
    }
}
