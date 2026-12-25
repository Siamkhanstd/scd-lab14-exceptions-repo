import java.util.Scanner;

// Task 1: handling division by zero with ArithmeticException
public class DivisionByZero {

    static int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numerator: ");
        int a = sc.nextInt();
        System.out.print("Enter denominator: ");
        int b = sc.nextInt();

        try {
            int result = divide(a, b);
            System.out.println("Result: " + a + " / " + b + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: cannot divide by zero.");
            System.out.println("Exception message: " + e.getMessage());
        } finally {
            System.out.println("Division attempt finished.");
        }
        sc.close();
    }
}
