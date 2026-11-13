import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/** Modern file I/O: Path, Files, try-with-resources. */
public class NioDemo {
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("niodemo");
        Path file = dir.resolve("notes.txt");

        // write: one call
        Files.writeString(file, "alpha\nbeta\ngamma\n");

        // read: one call (whole file) ...
        System.out.println(Files.readString(file).length() + " characters");
        List<String> lines = Files.readAllLines(file);
        System.out.println(lines);

        // ... or lazily line by line (large files). Streams must be closed: try-with-resources
        try (Stream<String> s = Files.lines(file)) {
            System.out.println(s.filter(l -> l.contains("a")).count() + " lines contain 'a'");
        }

        // classic buffered reader/writer, with an explicit charset and automatic close
        Path copy = dir.resolve("copy.txt");
        try (BufferedReader in = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             BufferedWriter out = Files.newBufferedWriter(copy, StandardCharsets.UTF_8)) {
            String line;
            while ((line = in.readLine()) != null) {
                out.write(line.toUpperCase());
                out.newLine();
            }
        }
        System.out.println(Files.readString(copy).replace("\n", "|"));

        // a missing file throws a checked IOException subclass
        try { Files.readString(dir.resolve("missing.txt")); }
        catch (java.nio.file.NoSuchFileException e) { System.out.println("NoSuchFileException"); }

        try (Stream<Path> list = Files.list(dir)) { System.out.println(list.count() + " files in the directory"); }
        Files.delete(copy); Files.delete(file); Files.delete(dir);
    }
}
