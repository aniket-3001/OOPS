import java.lang.*;
import java.util.*;

class Address implements Cloneable {
    public int houseNo;

    public int getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(int num) {
        this.houseNo = num;
    }

    public Address(int houNo) {
        this.houseNo = houNo;
    }

    @Override
    public Address clone() throws CloneNotSupportedException {
        Address clone = (Address) super.clone();
        return clone;
    }
}

public class Employee implements Cloneable {
    private int id;
    private String name;
    public Address address;

    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }

    // getter and setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Employee(int id, String name, Address address) {
        // super();
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public Employee clone() throws CloneNotSupportedException {
        Employee cloned_emp = (Employee) super.clone();

        cloned_emp.address = this.address.clone();

        return cloned_emp;
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Address adr1 = new Address(311);
        Employee emp = new Employee(29, "Singh", adr1);
        Employee emp2 = emp.clone();

        System.out.println("Before change");
        System.out.println(emp.getID() + " " + emp.getName() + " " + emp.getAddress().getHouseNo());
        System.out.println(emp2.getID() + " " + emp2.getName() + " " + emp2.getAddress().getHouseNo());
        
        emp.address.houseNo = 111;

        System.out.println("After change");
        System.out.println(emp.getID() + " " + emp.getName() + " " + emp.getAddress().getHouseNo());
        System.out.println(emp2.getID() + " " + emp2.getName() + " " + emp2.getAddress().getHouseNo());
    }
}
