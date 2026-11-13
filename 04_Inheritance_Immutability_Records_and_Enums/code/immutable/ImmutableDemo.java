import java.util.ArrayList;
import java.util.List;

class Tire {                                              // a MUTABLE class
    private int size;
    Tire(int size) { this.size = size; }
    int getSize() { return size; }
    void setSize(int size) { this.size = size; }
}

/** A class that LOOKS immutable: all fields private final, no setters, but it leaks a mutable object. */
class LeakyMechanics {
    private final Tire tire;
    LeakyMechanics(Tire t) { this.tire = t; }
    Tire getTire() { return tire; }                       // representation exposure!
}

/** Immutable: private final fields, no mutators, defensive copies, class is final. */
final class Mechanics {
    private final String oilType;
    private final int numCylinders;
    private final Tire tire;
    private final List<String> history;

    Mechanics(String oil, int cylinders, Tire tire, List<String> history) {
        this.oilType = oil;
        this.numCylinders = cylinders;
        this.tire = new Tire(tire.getSize());             // copy IN: later changes to the argument cannot reach us
        this.history = new ArrayList<>(history);
    }
    String getOilType() { return oilType; }
    int getNumCylinders() { return numCylinders; }
    Tire getTire() { return new Tire(tire.getSize()); }   // copy OUT: callers get their own Tire
    List<String> getHistory() { return List.copyOf(history); }   // unmodifiable snapshot
}

public class ImmutableDemo {
    public static void main(String[] args) {
        LeakyMechanics leaky = new LeakyMechanics(new Tire(16));
        leaky.getTire().setSize(20);                      // the client changes the "immutable" object
        System.out.println("leaky tire size: " + leaky.getTire().getSize());

        Tire t = new Tire(16);
        List<String> h = new ArrayList<>(List.of("oil change"));
        Mechanics m = new Mechanics("5W-30", 4, t, h);
        t.setSize(99); h.add("tampered");                 // changing the originals ...
        m.getTire().setSize(50);                          // ... or the returned copy ...
        try { m.getHistory().add("x"); } catch (UnsupportedOperationException e) { System.out.println("history is read-only"); }
        System.out.println("safe tire size: " + m.getTire().getSize() + ", history: " + m.getHistory());
    }
}
