/** Singleton: at most one instance, with global access. Three ways to make the lazy version thread safe. */
class RandomGenerator {                                        // the lecture's (NOT thread safe) lazy version
    private static RandomGenerator gen = null;
    private RandomGenerator() { System.out.println("  constructing RandomGenerator"); }
    public static RandomGenerator getInstance() {
        if (gen == null) gen = new RandomGenerator();          // two threads could both see null here
        return gen;
    }
}
class SyncSingleton {                                          // fix 1: synchronize the accessor
    private static SyncSingleton instance;
    private SyncSingleton() {}
    public static synchronized SyncSingleton getInstance() { if (instance == null) instance = new SyncSingleton(); return instance; }
}
class HolderSingleton {                                        // fix 2: initialization-on-demand holder (lazy and thread safe)
    private HolderSingleton() {}
    private static class Holder { static final HolderSingleton INSTANCE = new HolderSingleton(); }
    public static HolderSingleton getInstance() { return Holder.INSTANCE; }
}
enum EnumSingleton { INSTANCE; public String hello() { return "hello from the enum singleton"; } }   // fix 3: the simplest

/** Comparators have no state, so they make great singletons. */
class LengthComparator implements java.util.Comparator<String> {
    private static LengthComparator comp = null;
    public static LengthComparator getInstance() { if (comp == null) comp = new LengthComparator(); return comp; }
    private LengthComparator() {}
    public int compare(String s1, String s2) { return Integer.compare(s1.length(), s2.length()); }
}

public class Singletons {
    public static void main(String[] args) {
        RandomGenerator a = RandomGenerator.getInstance(), b = RandomGenerator.getInstance();
        System.out.println("same instance: " + (a == b));
        // new RandomGenerator();                                // compile error: the constructor is private
        System.out.println((SyncSingleton.getInstance() == SyncSingleton.getInstance()) + " " + (HolderSingleton.getInstance() == HolderSingleton.getInstance()));
        System.out.println(EnumSingleton.INSTANCE.hello());
        System.out.println(LengthComparator.getInstance() == LengthComparator.getInstance());
    }
}
