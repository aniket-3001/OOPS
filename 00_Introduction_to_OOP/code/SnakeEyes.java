import java.util.Random;

/** Counting "snake eyes" (both dice show 1): procedural versus object-oriented. */
public class SnakeEyes {
    // ---- procedural (structured) approach: static helper methods and a shared Random
    static Random rand = new Random(42);
    static int roll(int numFaces) { return 1 + rand.nextInt(numFaces); }

    static int numSnakeEyesProcedural(int sides1, int sides2, int numThrows) {
        int count = 0;
        for (int i = 0; i < numThrows; i++)
            if (roll(sides1) == 1 && roll(sides2) == 1) count++;
        return count;
    }

    // ---- object-oriented approach: the actors (two Dice objects) do the work
    static int numSnakeEyesOop(int sides1, int sides2, int numThrows) {
        Dice die1 = new Dice(sides1), die2 = new Dice(sides2);
        int count = 0;
        for (int i = 0; i < numThrows; i++) {
            die1.roll();
            die2.roll();
            if (die1.getFaceValue() == 1 && die2.getFaceValue() == 1) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 1_000_000;
        System.out.println("expected about " + n / (6 * 13) + " snake eyes for dice with 6 and 13 faces");
        System.out.println("procedural: " + numSnakeEyesProcedural(6, 13, n));
        System.out.println("OOP       : " + numSnakeEyesOop(6, 13, n));

        Dice dice1 = new Dice(7), dice2 = new Dice(34);
        dice2.setFaceValue(4);
        dice2.setFaceValue(99);                    // rejected: not a legal face
        System.out.println(dice2);                 // toString() is used automatically
        int sum = dice1.getFaceValue() + dice2.getFaceValue();
        System.out.println("sum is at least 1 + 4 = 5: " + (sum >= 5));
    }
}
