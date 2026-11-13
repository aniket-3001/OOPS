class A { private String val; public A() { val = "A"; } public String getVal() { return val; } public void setVal(String v) { val = v; } public void func() { this.setVal("I am A"); } }
class B extends A { public B() { super(); this.setVal("am I A or B"); } @Override public void func() { this.setVal("I am B"); } }
public class Main { public static void main(String[] a) { A b = new B(); b.func(); System.out.println(b.getVal()); } }
