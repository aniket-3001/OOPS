import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/** Checked exceptions: handle them or declare them with throws. */
public class Checked {
    // option 1: declare (pass the buck to the caller)
    static int countChars(String fileName) throws FileNotFoundException, IOException {
        FileReader r = new FileReader(fileName);
        int total = 0;
        while (r.ready()) { r.read(); total++; }
        r.close();
        return total;
    }
    // option 2: try-with-resources: the reader is closed automatically, even when an exception occurs
    static int countCharsSafely(String fileName) {
        try (FileReader r = new FileReader(fileName)) {
            int total = 0;
            while (r.read() != -1) total++;
            return total;
        } catch (IOException e) {                         // FileNotFoundException is a subclass of IOException
            System.out.println("could not read: " + e.getMessage());
            return -1;
        }
    }
    public static void main(String[] args) throws Exception {
        java.io.File f = java.io.File.createTempFile("demo", ".txt");
        java.nio.file.Files.writeString(f.toPath(), "hello");
        System.out.println(countChars(f.getPath()) + " " + countCharsSafely(f.getPath()));
        System.out.println(countCharsSafely("/no/such/file.txt"));
        try { countChars("/no/such/file.txt"); } catch (FileNotFoundException e) { System.out.println("FileNotFoundException is-a IOException: " + (e instanceof IOException)); }
        f.delete();
    }
}
