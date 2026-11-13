public class CellSystem {
    public static void main(String[] args) {
        Camera s1 = new SmartPhone("Pixel", 123456);   // a smartphone used only as a camera
        s1.recordVideo();
        // s1.getNetworks();                            // not allowed: Camera does not declare it
        SmartPhone s2 = new SmartPhone("Galaxy", 654321);
        String[] networks = s2.getNetworks();
        s2.connectToNetwork(networks[1]);
        s2.pickCall();
    }
}
