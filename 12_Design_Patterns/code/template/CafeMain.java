/** Template Method: the superclass fixes the algorithm's skeleton; subclasses fill in the steps. */
abstract class Cafe {
    public void boilWater() { System.out.println("Boil Water"); }
    public void pourInCup() { System.out.println("Pour in Cup"); }

    public final void prepare() {                               // final: subclasses cannot change the recipe
        boilWater();
        brew();                                                  // step 2 differs
        pourInCup();
        addCondiments();                                         // step 4 differs
    }
    protected abstract void brew();
    protected abstract void addCondiments();
}
class Coffee extends Cafe {
    @Override protected void brew() { System.out.println("Brew Coffee"); }
    @Override protected void addCondiments() { System.out.println("Add Sugar and Milk"); }
}
class Tea extends Cafe {
    @Override protected void brew() { System.out.println("Steep Tea Bag"); }
    @Override protected void addCondiments() { System.out.println("Add Sugar and Lemon"); }
}
public class CafeMain {
    public static void main(String[] args) {
        new Coffee().prepare();
        System.out.println();
        new Tea().prepare();
    }
}
