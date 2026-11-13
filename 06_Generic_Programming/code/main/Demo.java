import java.util.*;

public class Demo {
    // ---- generic METHOD with a bounded type parameter: T must be Comparable to itself
    static <T extends Comparable<T>> T max(List<T> list) {
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    // ---- wildcards
    static void printAll(List<?> list) { for (Object o : list) System.out.print(o + " "); System.out.println(); }   // any list
    static double sum(List<? extends Number> list) { double s = 0; for (Number n : list) s += n.doubleValue(); return s; }   // upper bound: read
    static void fill(List<? super Integer> list) { for (int i = 1; i <= 3; i++) list.add(i); }                  // lower bound: write

    // the alternative to ? with a named bound (a type parameter DECLARED with its bound)
    static <T extends Number> double sum2(List<T> list) { double s = 0; for (T n : list) s += n.doubleValue(); return s; }

    public static void main(String[] args) {
        MyGenericList<String> strList = new MyGenericList<String>();
        MyGenericList<Integer> intList = new MyGenericList<>();             // diamond: the compiler infers Integer
        strList.add("hello"); intList.add(1);
        String s = strList.get(0);                                           // no cast
        // strList.add(5);                                                    // compile error: type checked at compile time
        System.out.println(s + " " + intList.get(0));

        MyGenericList<Pair<String, Integer>> db = new MyGenericList<>();    // nested type arguments
        db.add(new Pair<>("John", 2343)); db.add(new Pair<>("Susane", 8908));
        System.out.println(db.get(1).getKey() + " -> " + db.get(1).getValue());

        System.out.println(max(Arrays.asList(3, 9, 4)) + " " + max(Arrays.asList("pear", "apple", "zebra")));
        printAll(List.of(1, 2)); printAll(List.of("a", "b"));
        System.out.println(sum(List.of(1, 2, 3)) + " " + sum(List.of(1.2, 2.3, 3.5)) + " " + sum2(List.of(1, 2)));
        List<Number> numbers = new ArrayList<>(); List<Object> objects = new ArrayList<>();
        fill(numbers); fill(objects);                                         // Number and Object are supertypes of Integer
        System.out.println(numbers + " " + objects);

        // arrays are covariant, generics are invariant
        Object[] arr = new Integer[2];
        try { arr[0] = "x"; } catch (ArrayStoreException e) { System.out.println("ArrayStoreException (arrays check at run time)"); }
        // List<Object> bad = new ArrayList<Integer>();                      // compile error: generics are invariant

        // type erasure: at run time both lists have the same class
        System.out.println(new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass());
    }
}
