public class SmartPhone extends CellPhone implements Wifi, Camera {
    // A subclass must call a superclass constructor: CellPhone has no no-argument constructor.
    public SmartPhone(String name, int number) { super(name, number); }

    @Override public void takeSnap() { System.out.println("Taking snap"); }
    @Override public void recordVideo() { System.out.println("Recording Video"); }
    @Override public String[] getNetworks() {
        System.out.println("Getting List of Networks");
        return new String[] {"Jio4G", "STUDENTS-N", "FACULTY-N"};
    }
    @Override public void connectToNetwork(String network) { System.out.println("Connecting to " + network); }
}
