public class ClassInit {
    static class Config {
        static { System.out.println("Config class initialised"); }
        static final int CONSTANT = 7;               // compile-time constant: does NOT trigger initialisation
        static int value = 1;
    }
    static class Child extends Parent {
        static { System.out.println("Child static block"); }
        Child() { System.out.println("Child constructor"); }
    }
    static class Parent {
        static { System.out.println("Parent static block"); }
        Parent() { System.out.println("Parent constructor"); }
    }

    public static void main(String[] args) {
        System.out.println("main starts");
        System.out.println(Config.CONSTANT);         // inlined by the compiler
        System.out.println("before first real use");
        System.out.println(Config.value);            // first real use: class is loaded and initialised now
        new Child();                                 // superclass first, statics before constructors
        new Child();                                 // statics run only once
    }
}
