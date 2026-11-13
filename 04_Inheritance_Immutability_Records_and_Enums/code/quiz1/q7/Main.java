class Animal { private String sound = "Some sound"; public void makeSound() { System.out.println(sound); } }
class Dog extends Animal { private String sound = "Bark"; public void makeSound() { super.makeSound(); } }
public class Main { public static void main(String[] a) { new Dog().makeSound(); } }
