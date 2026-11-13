/** How the JVM unwinds the call stack; getMessage / toString / printStackTrace. */
public class StackTrace {
    static void d() { throw new IllegalArgumentException("bad value"); }
    static void c() { d(); }
    static void b() { try { c(); } catch (NullPointerException e) { System.out.println("never"); } }   // no matching handler: unwinds
    static void a() { try { b(); } catch (IllegalArgumentException e) {
        System.out.println("caught in a(): " + e.getMessage());          // detail message
        System.out.println(e);                                           // toString(): class name + message
        StackTraceElement[] t = e.getStackTrace();
        System.out.println("innermost frame: " + t[0].getMethodName() + ", then " + t[1].getMethodName() + ", " + t[2].getMethodName() + ", " + t[3].getMethodName());
    } }
    public static void main(String[] args) { a(); }
}
