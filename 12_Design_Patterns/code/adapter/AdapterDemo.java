import java.util.ArrayList;
import java.util.List;

/** Adapter: make an object with the right functionality but the wrong interface fit the interface the client wants. */
interface Movable { void move(); }
class Car implements Movable { public void move() { System.out.println("Car is moving"); } }
class Bike implements Movable { public void move() { System.out.println("Bike is moving"); } }

interface Flyable { void fly(); }                              // the ADAPTEE interface: cannot be changed
class Airplane implements Flyable { public void fly() { System.out.println("Airplane is flying"); } }
class Drone implements Flyable { public void fly() { System.out.println("Drone is flying"); } }

class FlyableAdapter implements Movable {                      // the ADAPTER: speaks Movable, delegates to a Flyable
    private final Flyable type;
    FlyableAdapter(Flyable type) { this.type = type; }
    public void move() { type.fly(); }
}

public class AdapterDemo {
    public static void main(String[] args) {
        List<Movable> mylist = new ArrayList<Movable>();       // the client only understands Movable
        mylist.add(new Car()); mylist.add(new Bike());
        mylist.add(new FlyableAdapter(new Airplane())); mylist.add(new FlyableAdapter(new Drone()));
        for (Movable obj : mylist) obj.move();
    }
}
