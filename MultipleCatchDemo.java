import java.util.Scanner;

// Task 3: one try block with multiple catch blocks
public class MultipleCatchDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Divide 100 by a number");
        System.out.println("2. Get length of a name that may be null");
        System.out.println("3. Read element from an array");
        System.out.print("Choose test case: ");
        int choice = sc.nextInt();

        try {
            if (choice == 1) {
                System.out.print("Enter divisor: ");
                int d = sc.nextInt();
                System.out.println("100 / " + d + " = " + (100 / d));
            } else if (choice == 2) {
                String name = null;   // name was never set
                System.out.println("Name length: " + name.length());
            } else if (choice == 3) {
                int[] data = new int[3];
                System.out.println("data[5] = " + data[5]);
            } else {
                System.out.println("Invalid choice, nothing to test.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: the name object is null.");
        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e);
        } finally {
            System.out.println("finally block: test case " + choice + " finished.");
        }
        sc.close();
    }
}
