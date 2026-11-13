interface MyInterface {
    public void print();
}

class A implements MyInterface {              // dashed arrow with a hollow triangle: realization (implements)
    private B i;                              // filled diamond A-B: A is composed of / owns a B
    public void print() { System.out.println("Print done"); }
}

class B extends D {                           // solid arrow with a hollow triangle: generalization (extends)
    void task(E e) { System.out.println("Task over"); }   // dashed arrow B -> E: E only appears as a parameter (dependency)
}

class C {
    private B i;                              // the attribute "- i: B" shown in the box
    C(B b) { i = b; }                         // the operation "+ C(b: B)"
}

class D {
    private int j;
}

class E {
    private int k;
}

public class Skeleton {
    public static void main(String[] args) {
        new B().task(new E());
        new A().print();
        new C(new B());
    }
}
