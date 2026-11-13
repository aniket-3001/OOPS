import java.util.ArrayList;

class A { int x; A(int x) { this.x = x; } }
class B extends A { B(int x) { super(x); } }
class C extends A { C(int x) { super(x); } }
class D extends C { D(int x) { super(x); } }

/** Quiz 2 Q1: which of A, B, C, D, Object are allowed as the type argument of  ArrayList<? super C> ? */
public class SuperWildcard {
    public static void main(String[] args) {
        ArrayList<? super C> l1 = new ArrayList<A>();        // A: allowed (A is a supertype of C)
        ArrayList<? super C> l2 = new ArrayList<C>();        // C: allowed (C itself)
        ArrayList<? super C> l3 = new ArrayList<Object>();   // Object: allowed
        // ArrayList<? super C> l4 = new ArrayList<B>();     // B: compile error (sibling, not a supertype)
        // ArrayList<? super C> l5 = new ArrayList<D>();     // D: compile error (a SUBtype of C)
        ((ArrayList<? super C>) l2).add(new D(1));           // writing: any C (or subclass) can be added
        System.out.println("ok " + l1.size() + l2.size() + l3.size());
        // C c = l2.get(0);                                  // reading gives only Object
    }
}
