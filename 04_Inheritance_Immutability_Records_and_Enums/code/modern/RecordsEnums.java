import java.util.*;

public class RecordsEnums {
    // record: immutable data carrier; canonical constructor, accessors, equals, hashCode, toString generated
    record Money(long cents, String currency) {
        Money {                                               // compact constructor: validation
            if (cents < 0) throw new IllegalArgumentException("negative: " + cents);
            Objects.requireNonNull(currency);
        }
        Money plus(Money o) {
            if (!currency.equals(o.currency)) throw new IllegalArgumentException("currency mismatch");
            return new Money(cents + o.cents, currency);
        }
        static Money of(long cents) { return new Money(cents, "INR"); }   // static factory in a record
    }

    // enum with fields, constructor, methods and a per-constant body
    enum Level {
        BASIC(20), PREMIUM(50) {
            @Override String label() { return "Premium (best)"; }
        };
        private final int fee;
        Level(int fee) { this.fee = fee; }
        int fee() { return fee; }
        String label() { return name().charAt(0) + name().substring(1).toLowerCase(); }
    }

    public static void main(String[] args) {
        Money m = Money.of(250), n = Money.of(250);
        System.out.println(m + " " + m.equals(n) + " " + (m == n) + " " + (m.hashCode() == n.hashCode()));
        System.out.println(m.plus(n).cents());
        try { new Money(-1, "INR"); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }

        for (Level l : Level.values()) System.out.println(l + " " + l.fee() + " " + l.label() + " " + l.ordinal());
        System.out.println(Level.valueOf("BASIC") == Level.BASIC);
        try { Level.valueOf("GOLD"); } catch (IllegalArgumentException e) { System.out.println("IllegalArgumentException"); }

        EnumMap<Level, Integer> sold = new EnumMap<>(Level.class);
        sold.merge(Level.BASIC, 1, Integer::sum); sold.merge(Level.BASIC, 1, Integer::sum); sold.merge(Level.PREMIUM, 1, Integer::sum);
        System.out.println(sold);

        // switch expression over an enum: exhaustive, no fall-through, yields a value
        for (Level l : Level.values()) {
            String perk = switch (l) { case BASIC -> "pay per attraction"; case PREMIUM -> "all attractions free"; };
            System.out.println(l + ": " + perk);
        }
    }
}
