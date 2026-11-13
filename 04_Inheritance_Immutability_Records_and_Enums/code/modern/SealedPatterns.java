import java.util.List;

public class SealedPatterns {
    // sealed: the compiler knows every permitted subtype, so a switch can be exhaustive without default
    sealed interface Shape permits Circle, Rect, Square { }
    record Circle(double r) implements Shape { }
    record Rect(double w, double h) implements Shape { }
    record Square(double side) implements Shape { }

    static double area(Shape s) {
        return switch (s) {
            case Circle c -> Math.PI * c.r() * c.r();
            case Rect(double w, double h) -> w * h;           // record pattern deconstructs the record
            case Square sq -> sq.side() * sq.side();
        };
    }

    static String describe(Object o) {
        return switch (o) {
            case null -> "null";
            case Integer i when i > 100 -> "big int " + i;     // guard
            case Integer i -> "int " + i;
            case String s -> "string of length " + s.length();
            case List<?> l -> "list of " + l.size();
            default -> "something else";
        };
    }

    public static void main(String[] args) {
        for (Shape s : List.of(new Circle(1), new Rect(2, 3), new Square(4)))
            System.out.printf("%s -> %.2f%n", s, area(s));
        for (Object o : new Object[]{5, 500, "hey", List.of(1, 2), 3.5, null}) System.out.println(describe(o));

        // pattern matching for instanceof: test and cast in one step
        Object x = "hello";
        if (x instanceof String str && str.length() > 3) System.out.println(str.toUpperCase());
    }
}
