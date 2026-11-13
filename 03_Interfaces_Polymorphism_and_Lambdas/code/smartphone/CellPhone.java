public class CellPhone {
    private final String modelName;
    private final int phoneNumber;            // 6-digit number the phone hosts
    public CellPhone(String name, int number) { this.modelName = name; this.phoneNumber = number; }
    public String getModelName() { return modelName; }
    public int getPhoneNumber() { return phoneNumber; }
    public void callNumber(int number) { System.out.println("Calling " + number); }
    public void pickCall() { System.out.println("Connecting... "); }
}
