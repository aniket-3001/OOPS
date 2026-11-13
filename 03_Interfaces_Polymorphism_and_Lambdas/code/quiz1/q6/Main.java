class Parent { public void MethodinParent() { System.out.println("Called in Parent"); } }
class Child extends Parent { public void MethodinChild() { System.out.println("Called in Child"); } }
public class Main { public static void main(String[] a) { Parent p = new Child(); p.MethodinChild(); } }
