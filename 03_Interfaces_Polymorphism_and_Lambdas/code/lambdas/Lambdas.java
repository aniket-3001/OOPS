import java.util.*;
import java.util.function.*;

public class Lambdas {
    @FunctionalInterface
    interface Validator<T> { boolean isValid(T t); }          // one abstract method => lambda target

    static <T> List<T> keep(List<T> in, Validator<T> v) {
        List<T> out = new ArrayList<>();
        for (T t : in) if (v.isValid(t)) out.add(t);
        return out;
    }

    public static void main(String[] args) {
        Function<Integer, Integer> twice = x -> x * 2;
        Function<Integer, Integer> plus3 = x -> x + 3;
        System.out.println(twice.andThen(plus3).apply(5));     // plus3(twice(5)) = 13
        System.out.println(twice.compose(plus3).apply(5));     // twice(plus3(5)) = 16

        Predicate<String> empty = String::isEmpty;             // method reference
        System.out.println(empty.negate().test("a") + " " + empty.or(s -> s.length() > 3).test("hello"));

        Supplier<List<String>> maker = ArrayList::new;         // constructor reference
        List<String> l = maker.get(); l.add("x"); System.out.println(l);

        Consumer<String> printer = System.out::println;
        printer.accept("consumed");

        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        System.out.println(add.apply(2, 3));

        System.out.println(keep(List.of(1, 2, 3, 4, 5, 6), n -> n % 2 == 0));

        // sorting with Comparator factories (compare with Module 05)
        List<String> words = new ArrayList<>(List.of("pear", "fig", "banana", "kiwi"));
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(words);

        // captured variables must be effectively final
        int base = 10;
        Function<Integer, Integer> addBase = x -> x + base;
        // base++;   // would not compile: "local variables referenced from a lambda expression must be final or effectively final"
        System.out.println(addBase.apply(1));
    }
}
