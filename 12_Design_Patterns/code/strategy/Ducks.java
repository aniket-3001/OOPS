/** Strategy: the flying behaviour is an object that can be swapped, instead of an inherited method to override. */
interface Flyable { void fly(); }
class CanFly implements Flyable { public void fly() { System.out.println("I can Fly"); } }
class CannotFly implements Flyable { public void fly() { System.out.println("I don't Fly"); } }

abstract class Duck {
    private final String name;
    private Flyable flyStatus;                                  // the strategy
    Duck(String n, Flyable f) { this.name = n; this.flyStatus = f; }
    void setFlyStatus(Flyable f) { this.flyStatus = f; }        // behaviour can change at RUN time
    void type() { System.out.println("I am " + name + " Duck"); }
    void speak() { System.out.println("I can quack"); }
    void swim() { System.out.println("I can swim"); }
    void tryFlying() { flyStatus.fly(); }                       // delegation
    abstract void home();
    void display() { type(); speak(); swim(); tryFlying(); home(); }
}
class Dabbler extends Duck { Dabbler() { super("Dabbler", new CanFly()); } void home() { System.out.println("My home is on ground"); } }
class Wood extends Duck { Wood() { super("Wood", new CanFly()); } void home() { System.out.println("My home is on trees"); } }
class Rubber extends Duck {
    Rubber() { super("Rubber", new CannotFly()); }
    @Override void speak() { System.out.println("I can Squeak"); }
    void home() { System.out.println("Your home is my home"); }
}

public class Ducks {
    public static void main(String[] args) {
        Duck[] ducks = { new Wood(), new Dabbler(), new Rubber() };
        for (Duck d : ducks) { d.display(); System.out.println(); }
        ducks[2].setFlyStatus(new CanFly());                     // give the rubber duck a jet engine at run time
        ducks[2].tryFlying();
    }
}
