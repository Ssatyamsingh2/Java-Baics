public class Studdent {
    String name;
    int age;
    // Constructor for the Person class that initializes the name and age variables
    public Studdent(String name, int age) {
        // Set the name variable to the provided name parameter
        this.name = name;
        // Set the age variable to the provided age parameter
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
        
    }
    public static void main(String[] args) {
        Studdent s1=new Studdent("satyam",21);
        Studdent s2=new Studdent("Anushka",21);
        s1.display();
        s2.display();
        
    }
}
