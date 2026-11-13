import java.io.*;

class Address { private String city; Address(String c) { city = c; } }                    // NOT Serializable

class Manager implements Serializable {
    private static final long serialVersionUID = 42L;                                       // our own version id
    private String name;
    private transient String password;                                                      // transient: never written
    private static int created;                                                             // static: class state, not object state
    Manager(String n, String p) { name = n; password = p; created++; }
    public String toString() { return "Manager(" + name + ", password=" + password + ")"; }
    static int getCreated() { return created; }
}

class ManagerWithAddress implements Serializable {
    private String name; private Address addr;                                              // field of a non-serializable class
    ManagerWithAddress(String n, String city) { name = n; addr = new Address(city); }
}

class Employee { private String address; Employee(String a) { address = a; } }               // superclass not Serializable, no default ctor
class SubManager extends Employee implements Serializable {
    private String name;
    SubManager(String n, String city) { super(city); name = n; }
}

class Employee2 implements Serializable { private String address; Employee2(String a) { address = a; } }   // fix: make the superclass Serializable
class SubManager2 extends Employee2 { private String name; SubManager2(String n, String city) { super(city); name = n; } }

public class Serial {
    static byte[] serialize(Object o) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) { out.writeObject(o); }
        return bytes.toByteArray();
    }
    static Object deserialize(byte[] b) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(b))) { return in.readObject(); }
    }

    public static void main(String[] args) throws Exception {
        Manager m = new Manager("Amy", "secret");
        Manager back = (Manager) deserialize(serialize(m));
        System.out.println("original: " + m + "\nrestored: " + back + "  (transient field is null; a new object, not the same one: " + (m != back) + ")");

        try { serialize(new ManagerWithAddress("Amy", "Delhi")); }
        catch (NotSerializableException e) { System.out.println("NotSerializableException: " + e.getMessage()); }

        byte[] data = serialize(new SubManager("Amy", "Delhi"));          // writing works ...
        try { deserialize(data); }                                        // ... reading fails
        catch (InvalidClassException e) { System.out.println("InvalidClassException: " + e.getMessage()); }

        Object ok = deserialize(serialize(new SubManager2("Amy", "Delhi")));
        System.out.println("after making the superclass Serializable: " + ok.getClass().getSimpleName() + " restored");
    }
}
