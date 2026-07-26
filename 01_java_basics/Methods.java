public class Methods {

    static void greet() {
        System.out.println("Welcome to Java!");
    }

    static int add(int a, int b) {
        return a + b;
    }

    static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        greet();

        int sum = add(20, 30);
        System.out.println("Sum = " + sum);

        System.out.println("Square = " + square(6));
    }
}