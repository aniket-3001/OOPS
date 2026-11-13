import java.util.*;

public class SmallFeatures {
    public static void main(String[] args) {
        // var: local type inference (the type is still static)
        var names = new ArrayList<String>();
        names.add("x");
        var map = new HashMap<String, List<Integer>>();
        map.computeIfAbsent("k", k -> new ArrayList<>()).add(1);
        System.out.println(names + " " + map);

        // text block
        String json = """
            {
              "name": "zoo",
              "open": true
            }
            """;
        System.out.print(json);

        // switch expression with several labels and yield
        int day = 6;
        String kind = switch (day) {
            case 1, 2, 3, 4, 5 -> "weekday";
            case 6, 7 -> { String t = "week"; yield t + "end"; }
            default -> throw new IllegalArgumentException("day " + day);
        };
        System.out.println(kind);

        // String helpers (Java 11+) and formatted()
        System.out.println("  hi ".strip() + "|" + "ab".repeat(3) + "|" + " ".isBlank() + "|" + "a,b".split(",").length + "|" + "%d items".formatted(3));

        // Objects helpers: null-safe equality, parameter checks
        System.out.println(Objects.equals(null, null) + " " + Objects.hash(1, 2) + " " + Objects.toString(null, "none"));
        try { Objects.requireNonNull(null, "name must not be null"); } catch (NullPointerException e) { System.out.println(e.getMessage()); }
    }
}
