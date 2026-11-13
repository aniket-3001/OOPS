public class StringPool {
    public static void main(String[] args) {
        String a = "java", b = "java";                 // literals: one pooled object
        String c = new String("java");                 // a new object on the heap
        System.out.println((a == b) + " " + (a == c) + " " + a.equals(c) + " " + (a == c.intern()));

        String d = "ja" + "va";                        // constant expression: folded at compile time -> pooled
        String part = "ja";
        String e = part + "va";                        // computed at run time -> new object
        final String fpart = "ja";
        String f = fpart + "va";                       // final constant variable: folded
        System.out.println((a == d) + " " + (a == e) + " " + (a == f) + " " + (a == e.intern()));

        // String is immutable: methods return new strings
        String s = "abc"; s.toUpperCase(); System.out.println(s + " " + s.toUpperCase());

        // concatenation in a loop: StringBuilder avoids creating n intermediate strings
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i).append(',');
        System.out.println(sb);
    }
}
