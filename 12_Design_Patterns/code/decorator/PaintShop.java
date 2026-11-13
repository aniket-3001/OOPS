/** Decorator: wrap an object to add behaviour while keeping the same interface. */
interface Vehicle { void paint(); }
class Bike implements Vehicle { public void paint() { System.out.println("White color Bike"); } }
class Car implements Vehicle { public void paint() { System.out.println("White color Car"); } }

abstract class VehicleDecorator implements Vehicle {            // abstract: clients cannot instantiate it directly
    private final Vehicle decoratedVehicle;
    public VehicleDecorator(Vehicle v) { this.decoratedVehicle = v; }
    public void paint() { decoratedVehicle.paint(); }
}
class BlueVehicleDecorator extends VehicleDecorator {
    public BlueVehicleDecorator(Vehicle v) { super(v); }
    @Override public void paint() { super.paint(); System.out.println("Now painted in Blue color"); }
}
class RedStripeDecorator extends VehicleDecorator {
    public RedStripeDecorator(Vehicle v) { super(v); }
    @Override public void paint() { super.paint(); System.out.println("Added a red stripe"); }
}

public class PaintShop {
    public static void main(String[] args) {
        Vehicle c1 = new Car();
        c1.paint();                                                // default white paint
        Vehicle c2 = new BlueVehicleDecorator(new Car());
        c2.paint();
        Vehicle c3 = new RedStripeDecorator(new BlueVehicleDecorator(new Bike()));   // decorators can be stacked
        c3.paint();
    }
}
