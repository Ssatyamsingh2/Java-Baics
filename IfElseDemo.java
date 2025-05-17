public class IfElseDemo {
    
    public static void main(String[] args) {
        int num=10; // Declare an integer variable num and assign it a value of 10
        // Check if num is greater than 0
        if(num>0) {
            System.out.println("Positive number"); // Print "Positive number" if num is greater than 0
        }
        // Check if num is less than 0
        else if(num<0) {
            System.out.println("Negative number"); // Print "Negative number" if num is less than 0
        }
        // If num is neither greater than 0 nor less than 0, it must be 0
        else {
            System.out.println("Zero"); // Print "Zero" if num is equal to 0
        }
    }
}
