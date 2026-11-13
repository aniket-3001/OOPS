import java.util.Random;

/** A die with a configurable number of faces (the lecture's Dice class, with its compile errors fixed). */
public class Dice {
    private static final Random RAND = new Random();   // the slide used `rand` without declaring it
    private final int numFaces;                         // maximum face value
    private int faceValue;                              // current value showing

    public Dice(int numFaces) {
        if (numFaces < 1) throw new IllegalArgumentException("a die needs at least one face");
        this.numFaces = numFaces;
        roll();
    }

    /** Rolls the die and returns the new face value (the slide's roll() was void yet used as an int). */
    public int roll() {
        faceValue = 1 + RAND.nextInt(numFaces);
        return faceValue;
    }

    /** Mutator with a restriction: only legal face values are accepted. */
    public void setFaceValue(int value) {
        if (value >= 1 && value <= numFaces) faceValue = value;   // the slide only checked the upper limit
    }

    public int getFaceValue() { return faceValue; }
    public int getNumFaces() { return numFaces; }

    @Override
    public String toString() {
        return "number of faces " + numFaces + ", current face value " + faceValue;
    }
}
