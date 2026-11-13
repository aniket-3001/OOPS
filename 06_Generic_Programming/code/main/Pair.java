/** Two type parameters. */
public class Pair<T1, T2> {
    private final T1 key;
    private final T2 value;
    public Pair(T1 k, T2 v) { key = k; value = v; }
    public T1 getKey() { return key; }
    public T2 getValue() { return value; }
    @Override public String toString() { return key + "=" + value; }
}
