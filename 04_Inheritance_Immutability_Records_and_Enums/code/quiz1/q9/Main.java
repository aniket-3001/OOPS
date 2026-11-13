class Parent { public void greet() { System.out.println("Hello from Parent"); } }
class Child extends Parent {
    @Override public void greet() { System.out.println("Hello from Child"); }
    public void callGreetInChild() { this.greet(); }
    public void callGreetInParent() { super.greet(); }
}
public class Main { public static void main(String[] a) { Child c = new Child(); c.callGreetInChild(); c.callGreetInParent(); } }
