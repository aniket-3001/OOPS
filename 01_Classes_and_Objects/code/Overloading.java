/** Method overloading: same name, different parameter lists. The compiler chooses at compile time. */
public class Overloading {
    static String describe(int x)         { return "int " + x; }
    static String describe(long x)        { return "long " + x; }
    static String describe(double x)      { return "double " + x; }
    static String describe(String s)      { return "String " + s; }
    static String describe(Object o)      { return "Object " + o; }
    static String describe(int a, int b)  { return "two ints " + a + "," + b; }

    public static void main(String[] args) {
        System.out.println(describe(5));          // exact match: int
        System.out.println(describe(5L));         // long
        System.out.println(describe(5.0f));       // float widens to double
        System.out.println(describe('a'));        // char widens to int
        System.out.println(describe("hi"));       // String is more specific than Object
        System.out.println(describe(new int[0].length)); // int
        Object o = "hi";
        System.out.println(describe(o));          // chosen by the DECLARED type: Object
        System.out.println(describe(1, 2));
    }
}
