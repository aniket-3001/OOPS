import java.util.*;
public class Nulls { public static void main(String[] args) {
    try { TreeSet<String> s = new TreeSet<>(); s.add(null); System.out.println("a) ok"); } catch (NullPointerException e) { System.out.println("a) TreeSet.add(null): NullPointerException"); }
    try { HashMap<String,String> m = new HashMap<>(); m.put(null, null); System.out.println("b) HashMap.put(null,null): ok"); } catch (NullPointerException e) { System.out.println("b) NPE"); }
    try { ArrayList<String> a = new ArrayList<>(); a.add(null); System.out.println("c) ArrayList.add(null): ok"); } catch (NullPointerException e) { System.out.println("c) NPE"); }
    try { HashSet<String> s = new HashSet<>(); s.add(null); System.out.println("d) HashSet.add(null): ok"); } catch (NullPointerException e) { System.out.println("d) NPE"); }
    try { new ArrayDeque<String>().add(null); } catch (NullPointerException e) { System.out.println("ArrayDeque.add(null): NullPointerException"); }
    try { new TreeMap<String,String>().put(null, "v"); } catch (NullPointerException e) { System.out.println("TreeMap.put(null key): NullPointerException"); }
} }
