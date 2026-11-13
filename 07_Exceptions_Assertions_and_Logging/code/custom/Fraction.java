/** Quiz 3 coding question 2: a Fraction that never allows a zero denominator. */
class InvalidFractionException extends RuntimeException {          // unchecked: callers need not declare it
    public InvalidFractionException(String message) { super(message); }
}

public class Fraction {
    private final int numerator, denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) throw new InvalidFractionException("Denominator is 0");
        this.numerator = numerator;
        this.denominator = denominator;
    }
    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }

    /** a/b + c/d = (ad + cb) / bd */
    public Fraction add(Fraction other) {
        return new Fraction(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator);
    }
    /** (a/b) / (c/d) = ad / bc ; fails with InvalidFractionException when c = 0 (the new denominator is 0) */
    public Fraction divide(Fraction other) {
        if (other.numerator == 0) throw new InvalidFractionException("Invalid division: divisor is zero");
        return new Fraction(numerator * other.denominator, denominator * other.numerator);
    }
    @Override public String toString() { return numerator + "/" + denominator; }

    public static void main(String[] args) {
        Fraction half = new Fraction(1, 2), third = new Fraction(1, 3);
        System.out.println(half.add(third) + "  " + half.divide(third));       // 5/6  3/2
        try { new Fraction(1, 0); } catch (InvalidFractionException e) { System.out.println("caught: " + e.getMessage()); }
        try { half.divide(new Fraction(0, 5)); } catch (InvalidFractionException e) { System.out.println("caught: " + e.getMessage()); }
    }
}
