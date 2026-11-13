import java.io.*;
import java.nio.file.Files;
import java.util.Scanner;

/** Byte streams, character streams, buffered streams: copying a file four ways (with try-with-resources). */
public class Streams {
    static void copyBytes(String from, String to) throws IOException {
        try (FileInputStream in = new FileInputStream(from);          // FileNotFoundException
             FileOutputStream out = new FileOutputStream(to)) {       // both are closed automatically, in reverse order
            int c;
            while ((c = in.read()) != -1) out.write(c);               // one BYTE at a time; read() returns -1 at the end
        }
    }
    static void copyChars(String from, String to) throws IOException {
        try (FileReader in = new FileReader(from); FileWriter out = new FileWriter(to)) {
            int c;
            while ((c = in.read()) != -1) out.write(c);               // one CHARACTER (16-bit) at a time
        }
    }
    static void copyLines(String from, String to) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader(from));      // wrapping = chaining streams
             PrintWriter out = new PrintWriter(new FileWriter(to))) {
            String l;
            while ((l = in.readLine()) != null) out.println(l);       // one LINE at a time; PrintWriter does not throw IOException
        }
    }
    static void copyTokens(String from, String to) throws IOException {
        try (Scanner in = new Scanner(new BufferedReader(new FileReader(from)));
             PrintWriter out = new PrintWriter(new FileWriter(to))) {
            while (in.hasNext()) out.println(in.next());              // one white-space separated TOKEN at a time
        }
    }

    public static void main(String[] args) throws IOException {
        File dir = Files.createTempDirectory("io").toFile();
        String input = new File(dir, "input.txt").getPath(), output = new File(dir, "output.txt").getPath();
        Files.writeString(new File(input).toPath(), "one two\nthree\n");
        copyBytes(input, output);   System.out.println("bytes  : " + Files.readString(new File(output).toPath()).replace("\n", "|"));
        copyChars(input, output);   System.out.println("chars  : " + Files.readString(new File(output).toPath()).replace("\n", "|"));
        copyLines(input, output);   System.out.println("lines  : " + Files.readString(new File(output).toPath()).replace("\n", "|"));
        copyTokens(input, output);  System.out.println("tokens : " + Files.readString(new File(output).toPath()).replace("\n", "|"));

        // a single resource
        try (BufferedReader in = new BufferedReader(new FileReader(input))) {
            System.out.println("first line via try-with-resources: " + in.readLine());
        }
        // standard streams: System.in, System.out, System.err
        System.out.println(System.in.getClass().getSimpleName() + " / " + System.out.getClass().getSimpleName());
        new File(input).delete(); new File(output).delete(); dir.delete();
    }
}
