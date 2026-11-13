/** A coin that can be flipped. */
public class Coin {
    private static final int HEADS = 0;
    private int face;

    public Coin() { flip(); }

    public void flip() { face = (int) (Math.random() * 2); }

    public boolean isHeads() { return face == HEADS; }

    @Override
    public String toString() { return isHeads() ? "Heads" : "Tails"; }
}
