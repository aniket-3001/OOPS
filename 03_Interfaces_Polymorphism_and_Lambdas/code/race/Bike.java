public class Bike implements Transporter {
    public void pedal() { System.out.println("Bike: pedalling"); }
    public void dropKickstand() { System.out.println("Bike: kickstand down"); }
    @Override
    public void move() { this.pedal(); }
}
