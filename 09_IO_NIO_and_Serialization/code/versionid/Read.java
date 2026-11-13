import java.io.*;
public class Read { public static void main(String[] a) throws Exception { try (ObjectInputStream i = new ObjectInputStream(new FileInputStream("person.ser"))) { Person p = (Person) i.readObject(); System.out.println("read ok: " + p.name); } catch (InvalidClassException e) { System.out.println("InvalidClassException: " + e.getMessage()); } } }
