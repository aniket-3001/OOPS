/** Builder: many optional parameters, readable construction, immutable result, validation in one place. */
public class BuilderDemo {
    static final class Pizza {
        private final String size;           // required
        private final boolean cheese;
        private final boolean mushroom;
        private final int extraToppings;

        private Pizza(Builder b) { this.size = b.size; this.cheese = b.cheese; this.mushroom = b.mushroom; this.extraToppings = b.extraToppings; }

        static Builder builder(String size) { return new Builder(size); }

        static final class Builder {
            private final String size;
            private boolean cheese, mushroom;
            private int extraToppings;
            private Builder(String size) { this.size = java.util.Objects.requireNonNull(size); }
            Builder cheese(boolean v) { this.cheese = v; return this; }
            Builder mushroom(boolean v) { this.mushroom = v; return this; }
            Builder extraToppings(int n) { this.extraToppings = n; return this; }
            Pizza build() {
                if (extraToppings < 0 || extraToppings > 3) throw new IllegalStateException("extraToppings must be 0..3");
                return new Pizza(this);
            }
        }
        @Override public String toString() { return size + " cheese=" + cheese + " mushroom=" + mushroom + " extra=" + extraToppings; }
    }

    public static void main(String[] args) {
        // compare with new Pizza("large", true, false, 2): which boolean is which?
        System.out.println(Pizza.builder("large").cheese(true).extraToppings(2).build());
        System.out.println(Pizza.builder("small").build());
        try { Pizza.builder("small").extraToppings(9).build(); } catch (IllegalStateException e) { System.out.println(e.getMessage()); }
    }
}
