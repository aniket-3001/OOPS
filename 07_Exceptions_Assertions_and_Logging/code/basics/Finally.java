/** When does finally run? Almost always. */
public class Finally {
    @SuppressWarnings("finally")
    static int tryReturn() {
        try { return 1; }
        finally { System.out.println("  finally runs even though try returned"); }
    }
    @SuppressWarnings("finally")
    static int finallyOverrides() {
        try { return 1; }
        finally { return 2; }                       // a return in finally replaces the try's return (bad style)
    }
    static void rethrow() {
        try { throw new IllegalStateException("original"); }
        finally { System.out.println("  cleanup before the exception leaves the method"); }
    }
    public static void main(String[] args) {
        System.out.println("tryReturn = " + tryReturn());
        System.out.println("finallyOverrides = " + finallyOverrides());
        try { rethrow(); } catch (IllegalStateException e) { System.out.println("caught " + e.getMessage()); }
    }
}
