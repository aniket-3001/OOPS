import java.util.*;

public class MemoryErrors {
    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    static final List<byte[]> LEAK = new ArrayList<>();      // a static collection is a GC root: nothing in it is ever collected

    public static void main(String[] args) {
        try { recurse(); }
        catch (StackOverflowError e) { System.out.println("StackOverflowError after thousands of frames: " + (depth > 1000)); }

        if (args.length > 0 && args[0].equals("oom")) {
            try { while (true) LEAK.add(new byte[1024 * 1024]); }              // 1 MB each, never released
            catch (OutOfMemoryError e) { int mb = LEAK.size(); LEAK.clear(); System.out.println("OutOfMemoryError: " + e.getMessage() + " (held " + mb + " MB before failing)"); }
        }
    }
}
