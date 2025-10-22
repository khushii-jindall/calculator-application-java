public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed!");
        }
        return (double) a / b;
    }
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Addition (int): " + calc.add(5, 3));
        System.out.println("Addition (double): " + calc.add(2.5, 3.5));
        System.out.println("Subtraction: " + calc.subtract(10, 4));
        System.out.println("Multiplication: " + calc.multiply(3.2, 2.5));
        System.out.println("Division: " + calc.divide(10, 2));
    }
}
