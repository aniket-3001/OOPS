/** Dependency: Player uses a Die only as a method parameter; it neither owns nor remembers it. */
class Die {
    private int faceValue = 1;
    void roll() { faceValue = 1 + (int) (Math.random() * 6); }
    int getFaceValue() { return faceValue; }
}

class Player {
    int takeTurn(Die die) {                          // Die appears only in the signature
        die.roll();
        return die.getFaceValue();
    }
}

public class Dependency {
    public static void main(String[] args) {
        int v = new Player().takeTurn(new Die());
        System.out.println("rolled a value between 1 and 6: " + (v >= 1 && v <= 6));
    }
}
