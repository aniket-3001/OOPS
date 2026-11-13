public class Practice {
    public void some_method_in_a_class() {
        try {
            try {
                String s = null;
                int len = s.length();
            } catch (NullPointerException e) {
                System.out.println("1");
                throw new NullPointerException();
            } catch (Exception e) {
                System.out.println("2");
                throw new NullPointerException();
            } finally { System.out.println("3"); }
        } catch (Exception e) { System.out.println("4"); } finally { System.out.println("5"); }
    }
    public static void main(String[] a) { new Practice().some_method_in_a_class(); }
}
