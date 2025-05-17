
public class ParameterizedConstructor {
    int id;
    String name;

    public ParameterizedConstructor(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
    public static void main(String[] args) {
        ParameterizedConstructor obj1 = new ParameterizedConstructor(1, "satyam");
        ParameterizedConstructor obj2 = new ParameterizedConstructor(2, "Anushka");
        obj1.display();
        obj2.display();
    }
}
