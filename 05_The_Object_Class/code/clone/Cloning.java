import java.util.ArrayList;
import java.util.List;

/** clone(): shallow versus deep copy. */
class Address implements Cloneable {
    int houseNo;
    Address(int n) { houseNo = n; }
    @Override public Address clone() {
        try { return (Address) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
}

class Employee implements Cloneable {
    private int id; private String name; Address address;
    Employee(int id, String name, Address a) { this.id = id; this.name = name; this.address = a; }
    void setName(String n) { name = n; }
    @Override public String toString() { return id + " " + name + " " + address.houseNo; }

    /** SHALLOW: super.clone() copies the fields; the Address object is shared. */
    Employee shallow() {
        try { return (Employee) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
    /** DEEP: also clone every mutable object the fields refer to. */
    @Override public Employee clone() {
        try {
            Employee copy = (Employee) super.clone();
            copy.address = this.address.clone();
            return copy;
        } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
}

class BankAccount implements Cloneable {
    private String name; private List<String> transactions = new ArrayList<>();
    BankAccount(String n) { name = n; }
    void add(String t) { transactions.add(t); }
    List<String> get() { return transactions; }
    BankAccount shallow() { try { return (BankAccount) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(e); } }
    @Override public BankAccount clone() {
        BankAccount copy = shallow();
        copy.transactions = new ArrayList<>(transactions);       // copy the mutable list too
        return copy;
    }
}

class NotCloneable { Object tryClone() throws CloneNotSupportedException { return super.clone(); } }

public class Cloning {
    public static void main(String[] args) throws Exception {
        Employee emp = new Employee(29, "Singh", new Address(311));
        Employee assigned = emp;                                 // same object, two names
        Employee shallow = emp.shallow(), deep = emp.clone();
        emp.setName("Changed"); emp.address.houseNo = 23;
        System.out.println("original : " + emp);
        System.out.println("assigned : " + assigned + "   (same object)");
        System.out.println("shallow  : " + shallow + "   (name independent, address SHARED)");
        System.out.println("deep     : " + deep + "   (fully independent)");

        BankAccount b = new BankAccount("A"); b.add("t1");
        BankAccount s = b.shallow(), d = b.clone();
        b.add("t2");
        System.out.println("list shared by shallow copy: " + s.get() + "; deep copy keeps: " + d.get());
        try { new NotCloneable().tryClone(); } catch (CloneNotSupportedException e) { System.out.println("CloneNotSupportedException without Cloneable"); }
    }
}
