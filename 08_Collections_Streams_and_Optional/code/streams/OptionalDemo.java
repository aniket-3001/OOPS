import java.util.*;

public class OptionalDemo {
    static Optional<String> find(Map<String, String> m, String k) { return Optional.ofNullable(m.get(k)); }

    public static void main(String[] args) {
        Map<String, String> emails = Map.of("ann", "ann@example.com");

        Optional<String> a = find(emails, "ann"), b = find(emails, "bob");
        System.out.println(a + " " + b);
        System.out.println(a.map(String::toUpperCase).orElse("unknown"));
        System.out.println(b.map(String::toUpperCase).orElse("unknown"));
        System.out.println(b.or(() -> Optional.of("fallback")).get());
        b.ifPresentOrElse(v -> System.out.println("has " + v), () -> System.out.println("no value"));
        try { b.orElseThrow(() -> new NoSuchElementException("no email for bob")); }
        catch (NoSuchElementException e) { System.out.println(e.getMessage()); }

        // orElse always evaluates its argument; orElseGet is lazy
        a.orElse(expensive("orElse"));
        a.orElseGet(() -> expensive("orElseGet"));
        System.out.println("(orElseGet's supplier was never called)");

        try { Optional.of(null); } catch (NullPointerException e) { System.out.println("Optional.of(null) -> NullPointerException"); }
        System.out.println(Objects.requireNonNullElse(null, "default"));
    }
    static String expensive(String who) { System.out.println("computing for " + who); return "x"; }
}
