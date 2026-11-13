/** Constructor chaining and initialization order (lecture 2 question). */
public class Dog {
    private String name;
    private int breedId;
    private int regoId;
    private static int regoCounter;

    static {                                   // static block: runs once, when the class is loaded
        System.out.println("static block");
    }

    {                                          // instance initialization block: runs before the constructor body
        regoId = ++regoCounter;
        System.out.println("initialization block, regoId = " + regoId);   // line-z
    }

    public Dog(int breed) {
        System.out.println("Dog(int) body starts");
        this.breedId = breed;                  // line-y
    }

    public Dog(String name) {
        this(20);                              // must be the first statement: delegates to Dog(int)
        System.out.println("Dog(String) body continues");
        this.name = name;                      // line-x
    }

    public String toString() { return name + " breed=" + breedId + " rego=" + regoId; }

    public static void main(String[] args) {
        Dog djangho = new Dog("Djangho");
        System.out.println(djangho);
        System.out.println(new Dog(7));
    }
}
