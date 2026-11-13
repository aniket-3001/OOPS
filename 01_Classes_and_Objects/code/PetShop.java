/** Instances, references, parameters, reassignment, local vs instance variables. */
class Groomer {
    void groom(Dog d) { System.out.println("grooming " + d); }
}

public class PetShop {
    private Groomer groomer;                   // instance variable: lives as long as the PetShop

    public PetShop() {
        groomer = new Groomer();               // initialise instance variables in the constructor
        testGroomer();
    }

    void testGroomer() {
        Dog django = new Dog("Django");        // local variable: known only inside this method
        groomer.groom(django);                 // the object's reference is copied into the parameter
        django = new Dog("Rex");               // reassignment: django now refers to a different Dog
        groomer.groom(django);                 // the first Dog is now unreachable (garbage collectable)
    }

    public static void main(String[] args) {
        new PetShop();
        // default values and null
        class Holder { int n; String s; Groomer g; boolean b; double d; }
        Holder h = new Holder();
        System.out.println(h.n + " " + h.s + " " + h.g + " " + h.b + " " + h.d);
        try {
            h.g.groom(null);                   // calling a method on null
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught");
        }
    }
}
