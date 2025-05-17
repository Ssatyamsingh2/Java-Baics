public class DataType {
    public static void main(String[] args) {
        byte b = 127; // 1 byte
        short s = 32767; // 2 bytes
        int i = 2147483647; // 4 bytes
        long l = 9223372036854775807L; // 8 bytes

        float f = 3.14f; // 4 bytes
        double d = 3.141592653589793; // 8 bytes
        char c = 'A'; // 2 bytes
        boolean bool = true; // 1 bit
        String str = "Hello, World!"; // Reference type
        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Integer: " + i);

        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Character: " + c);
        System.out.println("Boolean: " + bool);
    }
}
