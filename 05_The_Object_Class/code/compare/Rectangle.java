import java.util.*;

/** Comparable: ONE natural ordering (here by area). compareTo can disagree with equals. */
public class Rectangle implements Comparable<Rectangle> {
    private final int sideA, sideB;
    public Rectangle(int a, int b) { sideA = a; sideB = b; }
    public int getSideA() { return sideA; }
    public int getSideB() { return sideB; }
    public int getArea() { return sideA * sideB; }

    @Override public int compareTo(Rectangle o) { return Integer.compare(getArea(), o.getArea()); }

    @Override public boolean equals(Object o) {
        if (o != null && getClass() == o.getClass()) { Rectangle r = (Rectangle) o; return sideA == r.sideA && sideB == r.sideB; }
        return false;
    }
    @Override public int hashCode() { return 31 * sideA + sideB; }
    @Override public String toString() { return sideA + "x" + sideB; }

    /** Comparator: any number of EXTERNAL orderings. */
    static class AreaComparator implements Comparator<Rectangle> {
        @Override public int compare(Rectangle r1, Rectangle r2) { return Integer.compare(r1.getArea(), r2.getArea()); }
    }
    static class SidesComparator implements Comparator<Rectangle> {
        @Override public int compare(Rectangle r1, Rectangle r2) {
            if (r1.getSideA() != r2.getSideA()) return Integer.compare(r1.getSideA(), r2.getSideA());
            return Integer.compare(r1.getSideB(), r2.getSideB());
        }
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(2, 32), r2 = new Rectangle(4, 16);      // both have area 64
        System.out.println("compareTo = " + r1.compareTo(r2) + ", equals = " + r1.equals(r2));
        List<Rectangle> list = new ArrayList<>(List.of(new Rectangle(4, 16), new Rectangle(3, 3), new Rectangle(2, 32), new Rectangle(1, 100)));
        Collections.sort(list);                                              // natural ordering: by area
        System.out.println("by area (natural): " + list);
        Collections.sort(list, new SidesComparator());                       // an external ordering
        System.out.println("by sides         : " + list);
        list.sort(new AreaComparator().reversed());                          // comparators can be reversed/combined
        System.out.println("area descending  : " + list);
        System.out.println("area diff overflow: " + (Integer.MAX_VALUE - (-1)) + "  (why not to subtract in compare)");
    }
}
