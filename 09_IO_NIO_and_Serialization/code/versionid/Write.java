import java.io.*;
public class Write { public static void main(String[] a) throws Exception { try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("person.ser"))) { o.writeObject(new Person()); } System.out.println("written"); } }
