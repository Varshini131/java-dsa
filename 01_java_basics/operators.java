public class operators {
    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

        // Logical Operators
        System.out.println((a > 0 && b > 0));
        System.out.println((a > 0 || b < 0));
        System.out.println(!(a > b));

        // Assignment Operators
        int x = 5;
        x += 3;
        System.out.println("x = " + x);

        // Unary Operators
        int y = 10;
        System.out.println(++y);
        System.out.println(y--);
        System.out.println(y);

        // Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Maximum = " + max);
    }
}