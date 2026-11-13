interface InterfaceA { void methodA(); }
interface InterfaceB { void methodB(); void methodC(); }
public class MyClass implements InterfaceA, InterfaceB {
    public void methodA() { System.out.println("Method A"); }
    public void methodB() { System.out.println("Method B"); }
    public static void main(String[] a) { new MyClass().methodA(); }
}
