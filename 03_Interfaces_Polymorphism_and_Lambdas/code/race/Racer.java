public class Racer {
    private final String name;
    public Racer(String name) { this.name = name; }

    /** One generic method replaces useCar, useBike, useHorse ... : polymorphism. */
    public void useTransportation(Transporter transport) {
        System.out.print(name + " -> ");
        transport.move();              // declared type Transporter, actual type decided at run time
    }
}
