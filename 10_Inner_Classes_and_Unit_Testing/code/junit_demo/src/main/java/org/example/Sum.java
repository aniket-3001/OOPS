package org.example;

/** Lecture example: a class whose equals() and toString() make assertEquals useful. */
public class Sum {
    private int var1, var2;
    public Sum(int v1, int v2) { var1 = v1; var2 = v2; }
    public int sum() { return var1 + var2; }
    public void incr() { var1++; var2++; }

    @Override public boolean equals(Object o) {
        if (o != null && getClass() == o.getClass()) { Sum s = (Sum) o; return var1 == s.var1 && var2 == s.var2; }
        return false;
    }
    @Override public int hashCode() { return 31 * var1 + var2; }
    @Override public String toString() { return "(" + var1 + "," + var2 + ")"; }
}
