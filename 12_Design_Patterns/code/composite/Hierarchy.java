import java.util.ArrayList;
import java.util.List;

/** Composite: individual objects and groups are treated uniformly through one interface. */
interface Employee { void print(); }
class Developer implements Employee { public void print() { System.out.println("Employee"); } }
class Manager implements Employee {
    private final List<Employee> emp = new ArrayList<Employee>();
    public void add(Employee e) { emp.add(e); }
    public void remove(Employee e) { emp.remove(e); }
    public void print() {
        System.out.println("Manager");
        for (Employee e : emp) e.print();                        // works the same for a Developer or another Manager
    }
}
public class Hierarchy {
    public static void main(String[] args) {
        Manager gm = new Manager();                              // declared as Manager: only Manager has add()
        Employee emp1 = new Developer(), emp2 = new Developer(), emp3 = new Developer();
        Manager manager = new Manager();
        gm.add(emp1); gm.add(manager);
        manager.add(emp2); manager.add(emp3);
        gm.print();                                              // prints every node of the tree
    }
}
