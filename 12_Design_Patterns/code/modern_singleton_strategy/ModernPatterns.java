import java.util.function.BinaryOperator;

/** Singleton done safely, and Strategy done with lambdas. */
public class ModernPatterns {

    // Singleton 1: enum (the simplest thread-safe singleton; also safe against reflection and serialization)
    enum Config {
        INSTANCE;
        private int hits;
        int hit() { return ++hits; }
    }

    // Singleton 2: initialization-on-demand holder (lazy, thread-safe, no synchronized)
    static class Registry {
        private Registry() { System.out.println("Registry created"); }
        private static class Holder { static final Registry INSTANCE = new Registry(); }
        static Registry getInstance() { return Holder.INSTANCE; }
    }

    // Strategy: the strategy interface is a functional interface, the strategies are lambdas
    static int apply(BinaryOperator<Integer> strategy, int a, int b) { return strategy.apply(a, b); }

    public static void main(String[] args) {
        Config.INSTANCE.hit();
        System.out.println(Config.INSTANCE.hit() + " hits, same instance: " + (Config.INSTANCE == Config.valueOf("INSTANCE")));

        System.out.println("before first use");
        System.out.println(Registry.getInstance() == Registry.getInstance());

        System.out.println(apply((x, y) -> x + y, 6, 3));
        System.out.println(apply((x, y) -> x * y, 6, 3));
        System.out.println(apply(Math::max, 6, 3));
    }
}
