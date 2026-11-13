public class Employee implements Cloneable {
    public int id; public String name;
    public Employee(int id, String name) { this.id = id; this.name = name; }
    @Override protected Object clone() throws CloneNotSupportedException { return super.clone(); }
    public static void main(String[] args) throws CloneNotSupportedException {
        Employee emp = new Employee(29, "Singh");
        Employee emp2 = (Employee) emp.clone();
        Employee emp3 = emp;
        emp.id = 30;
        emp2.name = "Sharma";
        System.out.println(emp.id + " " + emp.name);     // Statement 1
        System.out.println(emp2.id + " " + emp2.name);   // Statement 2
        System.out.println(emp3.id + " " + emp3.name);   // Statement 3
    }
}
