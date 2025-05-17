public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        System.out.println(a+b); // Addition
        System.out.println(a-b); // Subtraction
        System.out.println(a*b); // Multiplication
        System.out.println(a/b); // Division
        System.out.println(a%b); // Modulus
        System.out.println(a++); // Post-increment
        System.out.println(++a); // Pre-increment
        System.out.println(a--); // Post-decrement
        System.out.println(--a); // Pre-decrement
        System.out.println(a==b); // Equal to
        System.out.println(a!=b); // Not equal to
        System.out.println(a>b); // Greater than
        System.out.println(a<b); // Less than
        System.out.println(a>=b); // Greater than or equal to
        System.out.println(a<=b); // Less than or equal to
        System.out.println(a&b); // Bitwise AND
        System.out.println(a|b); // Bitwise OR
        System.out.println(a^b); // Bitwise XOR
        System.out.println(~a); // Bitwise NOT
        System.out.println(a<<1); // Left shift
        System.out.println(a>>1); // Right shift
        System.out.println(a>>>1); // Unsigned right shift
        System.out.println((a > 5) && (b > 15)); // Logical AND
        System.out.println((a > 5) || (b > 15)); // Logical OR (example: checks if either a > 5 or b > 15)
        System.out.println(!(a > 0)); // Logical NOT (example: negates the result of 'a > 0')
    }
}
