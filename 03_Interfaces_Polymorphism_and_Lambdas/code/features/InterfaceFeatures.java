import java.util.List;

/** What an interface may contain, and how interfaces relate to each other. */
interface Moveable {
    int MAX_SPEED = 100;                       // fields are implicitly public static final (constants)
    void moveLeft();
    void moveRight();

    default String describe() {                // Java 8+: a method with a body (inherited unless overridden)
        return getClass().getSimpleName() + " can move at most " + MAX_SPEED;
    }
    static Moveable none() {                   // Java 8+: static helper belonging to the interface
        return new Moveable() {
            public void moveLeft() {}
            public void moveRight() {}
        };
    }
}

interface Flyable extends Moveable {           // an interface may extend other interfaces (several, too)
    void flyUp();
    void flyDown();
}

class Car implements Moveable {
    public void moveLeft() { System.out.println("Car left"); }
    public void moveRight() { System.out.println("Car right"); }
}

class Airplane implements Flyable {            // must define the methods of Flyable AND of Moveable
    public void moveLeft() { System.out.println("Airplane left"); }
    public void moveRight() { System.out.println("Airplane right"); }
    public void flyUp() { System.out.println("Airplane up"); }
    public void flyDown() { System.out.println("Airplane down"); }
}

public class InterfaceFeatures {
    public static void main(String[] args) {
        List<Moveable> things = List.of(new Car(), new Airplane());   // an Airplane IS-A Flyable IS-A Moveable
        for (Moveable m : things) { m.moveLeft(); System.out.println(m.describe()); }
        System.out.println(Moveable.MAX_SPEED + " " + Moveable.none().describe().startsWith(""));
        // Moveable m = new Moveable();         // compile error: an interface cannot be instantiated
    }
}
