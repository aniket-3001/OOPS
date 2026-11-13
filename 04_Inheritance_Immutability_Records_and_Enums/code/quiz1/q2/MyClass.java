class Level1 { public void abc() { System.out.println("Level1"); } }
class Level2 extends Level1 { public void xyz() { System.out.println("Level2"); } }
class Level3 extends Level2 { public void mno() { System.out.println("Level3"); } }
public class MyClass { public static void main(String[] a) { new Level3().abc(); } }
