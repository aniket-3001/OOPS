import java.util.HashSet;
import java.util.Set;

/** Tutorial Question 1: default equals/toString, then overriding them (plus hashCode). */
class PlainEmployee {
    private int id; private String name;
    PlainEmployee(int id, String name) { this.id = id; this.name = name; }
}

class Employee {
    private final int id; private final String name;
    Employee(int id, String name) { this.id = id; this.name = name; }

    @Override public String toString() { return "Employee ID: " + id + "\nEmployee Name: " + name; }

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee e = (Employee) obj;
        return id == e.id && name.equals(e.name);          // String.equals compares VALUES
    }
    @Override public int hashCode() { return 31 * id + name.hashCode(); }   // equal objects => equal hash codes
}

public class EmployeeEquals {
    public static void main(String[] args) {
        PlainEmployee p1 = new PlainEmployee(14, "Raman"), p2 = new PlainEmployee(14, "Raman");
        System.out.println(p1.toString().startsWith("PlainEmployee@"));   // default toString: ClassName@hash
        System.out.println(p1.equals(p2) + " " + p1.equals(p1));         // default equals is ==

        Employee emp = new Employee(14, "Raman"), emp2 = new Employee(29, "Shreya"),
                 emp3 = new Employee(14, "Raman"), emp4 = emp;
        System.out.println(emp);                                          // Statement 1
        System.out.println(emp.equals(emp2));                             // Statement 2: false
        System.out.println(emp.equals(emp3));                             // Statement 3: true after overriding
        System.out.println(emp.equals(emp4));                             // Statement 4: true
        System.out.println(emp == emp3);                                  // == still compares references: false
        System.out.println(emp.equals(null) + " " + emp.equals("text"));  // false false (no exception)

        String a = "hello", b = new String("hello");
        System.out.println((a == b) + " " + a.equals(b));                 // false true

        Set<Employee> set = new HashSet<>();
        set.add(emp); set.add(emp3);                                      // equal objects: kept once, thanks to hashCode
        System.out.println("set size = " + set.size());
    }
}
