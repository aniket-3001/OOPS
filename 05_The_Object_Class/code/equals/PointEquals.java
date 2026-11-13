/** The lecture's five flaws when writing equals(), and the correct version. */
class Point {
    protected final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }

    // Flaw 1: equals(Point) does NOT override equals(Object): it only overloads it.
    public boolean equals(Point o) { return x == o.x && y == o.y; }
}

class PointInstanceof {                        // flaw 4/5: instanceof breaks symmetry when subclasses add state
    protected final int x, y;
    PointInstanceof(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object o) {
        if (o instanceof PointInstanceof) { PointInstanceof p = (PointInstanceof) o; return x == p.x && y == p.y; }
        return false;
    }
}
class Point3DInstanceof extends PointInstanceof {
    private final int z;
    Point3DInstanceof(int x, int y, int z) { super(x, y); this.z = z; }
    @Override public boolean equals(Object o) {
        if (o instanceof Point3DInstanceof) { Point3DInstanceof p = (Point3DInstanceof) o; return super.equals(o) && z == p.z; }
        return false;
    }
}

class GoodPoint {                               // the correct implementation: getClass()
    protected final int x, y;
    GoodPoint(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object o) {
        if (o != null && getClass() == o.getClass()) { GoodPoint p = (GoodPoint) o; return x == p.x && y == p.y; }
        return false;
    }
    @Override public int hashCode() { return 31 * x + y; }
}
class GoodPoint3D extends GoodPoint {
    private final int z;
    GoodPoint3D(int x, int y, int z) { super(x, y); this.z = z; }
    @Override public boolean equals(Object o) {
        if (o != null && getClass() == o.getClass()) { GoodPoint3D p = (GoodPoint3D) o; return super.equals(o) && z == p.z; }
        return false;
    }
    @Override public int hashCode() { return 31 * super.hashCode() + z; }
}

public class PointEquals {
    public static void main(String[] args) {
        Point p1 = new Point(5, 3), p2 = new Point(5, 3);
        Object o2 = p2;
        System.out.println("Flaw 1: p1.equals(p2) = " + p1.equals(p2) + " but p1.equals((Object) p2) = " + p1.equals(o2));

        PointInstanceof a = new PointInstanceof(1, 2);
        Point3DInstanceof b = new Point3DInstanceof(1, 2, 3);
        System.out.println("Flaw 5 (asymmetric): a.equals(b) = " + a.equals(b) + ", b.equals(a) = " + b.equals(a));

        GoodPoint g = new GoodPoint(1, 2); GoodPoint3D g3 = new GoodPoint3D(1, 2, 3);
        System.out.println("Correct : g.equals(g3) = " + g.equals(g3) + ", g3.equals(g) = " + g3.equals(g)
                + ", g.equals(new GoodPoint(1,2)) = " + g.equals(new GoodPoint(1, 2)) + ", g.equals(null) = " + g.equals(null));

        Object s = "hello";
        System.out.println("instanceof: " + (s instanceof String) + " " + (s instanceof Object) + " " + (null instanceof Object));
    }
}
