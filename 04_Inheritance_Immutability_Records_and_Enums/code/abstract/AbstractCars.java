/** Abstract class: declares loadPassengers() but cannot define it for every kind of car. */
abstract class Car {
    private final String driver;
    Car(String driver) { this.driver = driver; }          // a constructor is still needed (called via super())
    public String getDriver() { return driver; }
    public abstract void loadPassengers();                // declared, not defined: semicolon instead of a body
    public void describe() {                              // concrete methods are inherited as usual
        System.out.print(driver + "'s " + getClass().getSimpleName() + " carries: ");
        loadPassengers();                                 // dynamic binding picks the subclass version
    }
}

class Convertible extends Car {
    Convertible(String d) { super(d); }
    @Override public void loadPassengers() { System.out.println("1 passenger"); }
}

class Sedan extends Car {
    Sedan(String d) { super(d); }
    @Override public void loadPassengers() { System.out.println("4 passengers"); }
}

class Van extends Car {
    Van(String d) { super(d); }
    @Override public void loadPassengers() { System.out.println("6 passengers"); }
}

public class AbstractCars {
    public static void main(String[] args) {
        Car[] cars = { new Convertible("Ann"), new Sedan("Bob"), new Van("Cy") };
        for (Car c : cars) c.describe();
        // Car x = new Car("Dee");     // compile error: Car is abstract; cannot be instantiated
    }
}
