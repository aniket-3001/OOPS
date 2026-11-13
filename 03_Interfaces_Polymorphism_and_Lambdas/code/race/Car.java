public class Car implements Transporter {
    public void drive() { System.out.println("Car: driving"); }
    public void playRadio() { System.out.println("Car: radio on"); }
    @Override
    public void move() { this.drive(); }
}
