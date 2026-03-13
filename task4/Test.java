package task4;

public class Test {
    public static void main(String[] args) {

        Dog d1 = new Dog("Max", "Alice", 5, "Golden Retriever");
        Dog d2 = new Dog("Max", "Alice", 5, "Golden Retriever");

        System.out.println(d1);
        System.out.println("Dogs equal? " + d1.equals(d2));
    }
}
