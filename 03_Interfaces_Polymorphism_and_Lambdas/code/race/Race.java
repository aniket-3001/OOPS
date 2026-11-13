public class Race {
    public static void main(String[] args) {
        Racer dan = new Racer("Dan"), sophia = new Racer("Sophia");
        dan.useTransportation(new Car());
        sophia.useTransportation(new Bike());

        Transporter t = new Car();      // declared type Transporter, actual type Car
        t.move();                       // OK: declared in Transporter
        // t.playRadio();               // compile error: not declared in Transporter
        if (t instanceof Car c) c.playRadio();   // to use Car's extras, check and cast (pattern matching)

        Transporter[] fleet = { new Car(), new Bike(), () -> System.out.println("Lambda: gliding") };
        for (Transporter x : fleet) x.move();    // a one-method interface can even be a lambda
    }
}
