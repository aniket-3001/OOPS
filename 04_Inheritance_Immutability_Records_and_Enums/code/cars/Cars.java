/** Inheritance: Car is the superclass; Convertible and Sedan specialise it. */
class Engine {
    void start() { System.out.println("  engine started"); }
    void shutOff() { System.out.println("  engine off"); }
    void steamClean() { System.out.println("  engine steam-cleaned"); }
}

class Radio {
    void setFavorite(int slot, double mhz) { System.out.println("  preset " + slot + " = " + mhz); }
}

class Car {
    private Engine engine;                       // private: NOT directly accessible in subclasses
    private Radio myRadio;

    Car() {
        System.out.println("Car() constructor");
        engine = new Engine();
        myRadio = new Radio();
    }
    public void turnOnEngine() { engine.start(); }
    public void turnOffEngine() { engine.shutOff(); }
    public void drive() { System.out.println("  Car.drive: goFortyMPH"); }
    protected void cleanEngine() { engine.steamClean(); }          // subclasses may call it
    protected Radio getRadio() { return myRadio; }                 // controlled access to a private field
}

class Convertible extends Car {
    private boolean topDown;
    Convertible() {
        super();                                  // optional here: Java inserts super() automatically
        System.out.println("Convertible() constructor");
        setRadioPresets();
    }
    public void putTopDown() { topDown = true; System.out.println("  top is down"); }
    public void cleanCar() { this.cleanEngine(); }                 // uses the inherited method
    @Override
    public void drive() { System.out.println("  Convertible.drive: goSixtyMPH"); }   // overriding
    private void setRadioPresets() {
        this.getRadio().setFavorite(1, 95.5);
        this.getRadio().setFavorite(2, 92.3);
    }
}

class Sedan extends Car {
    @Override
    public void drive() {                                          // partial overriding: reuse the parent's version
        this.turnOnEngine();
        super.drive();
        System.out.println("  Sedan: add pin to map");
        super.drive();
    }
}

class Porsche extends Convertible { }                              // inherits everything from Convertible and Car

public class Cars {
    static void useTransportation(Car myCar) {                     // accepts Car and every subclass of Car
        myCar.drive();
    }

    public static void main(String[] args) {
        System.out.println("new Convertible():");
        Convertible c = new Convertible();
        c.turnOnEngine();                                          // inherited, defined in Car
        c.putTopDown();
        c.cleanCar();
        System.out.println("useTransportation with each car:");
        useTransportation(c);
        useTransportation(new Sedan());
        Car p = new Porsche();                                     // declared Car, actual Porsche
        useTransportation(p);                                      // Porsche inherits Convertible.drive()
        // p.putTopDown();                                         // compile error: Car has no putTopDown()
        ((Convertible) p).putTopDown();                            // legal with a cast (actual type is Convertible)
        // useTransportation(new Bike());                          // compile error: Bike is not a Car
    }
}
