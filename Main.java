class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int a) {
        return a * a;
    }
}
public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int sum = calc.add(5, 3);
        int product = calc.multiply(4, 6);
        int squareValue = calc.square(7);

        System.out.println("Addition        :" + sum);
        System.out.println("Multiplication  :" + product);
        System.out.println("Square          :" + squareValue);

        int result = calc.add(calc.square(3), calc.multiply(2, 5));
        System.out.println("Final Result    :" + result);
    }
}