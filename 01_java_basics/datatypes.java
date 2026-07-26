public class datatypes {
    public static void main(String[] args) {

        // Primitive Data Types

        byte byteValue = 100;
        short shortValue = 32000;
        int intValue = 100000;
        long longValue = 9876543210L;

        float floatValue = 10.5f;
        double doubleValue = 99.999;

        char grade = 'A';

        boolean isJavaFun = true;

        // Printing values

        System.out.println("Byte: " + byteValue);
        System.out.println("Short: " + shortValue);
        System.out.println("Int: " + intValue);
        System.out.println("Long: " + longValue);

        System.out.println();

        System.out.println("Float: " + floatValue);
        System.out.println("Double: " + doubleValue);

        System.out.println();

        System.out.println("Char: " + grade);

        System.out.println("Boolean: " + isJavaFun);

        System.out.println();

        // Non-Primitive Data Types

        String name = "Varshini";

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Name: " + name);

        System.out.println("First Number: " + numbers[0]);
    }
}