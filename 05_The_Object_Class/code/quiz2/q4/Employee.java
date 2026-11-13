public class Employee {
    public int id; public String name;
    public Employee(int id, String name) { this.id = id; this.name = name; }
    public static void main(String[] args) {
        Employee emp = new Employee(14, "Raman");
        Employee emp1 = new Employee(14, "Raman");
        Employee emp2 = emp;
        System.out.println(emp.equals(emp1)); // Statement-1
        System.out.println(emp.equals(emp2)); // Statement-2
    }
}
