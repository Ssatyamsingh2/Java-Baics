public class ConstructorOverloading {

    ConstructorOverloading() {
        System.out.println("Default Constructor ");
    }

    ConstructorOverloading(int a) {
        System.out.println("Parameterized Constructor with value: " + a);
    }

    public static void main(String[] args) {
        new ConstructorOverloading(); // Calls default constructor
        new ConstructorOverloading(10); // Calls parameterized constructor
    }

}
