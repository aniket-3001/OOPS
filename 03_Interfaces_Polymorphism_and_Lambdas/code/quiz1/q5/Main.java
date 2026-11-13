interface i1 { void growl(); }
class Animal implements i1 { public Animal() {} @Override public void growl() { System.out.println("The Animal growls"); } }
class Lion extends Animal { public Lion() {} public void growl() { System.out.println("The Lion Growls"); } }
public class Main { public static void main(String[] a) { Animal A = new Lion(); A.growl(); } }
