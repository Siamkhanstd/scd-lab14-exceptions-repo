import java.util.Scanner;

// Task 2: handling an invalid array index with ArrayIndexOutOfBoundsException
public class ArrayIndexDemo {

    public static void main(String[] args) {
        int[] marks = {78, 85, 62, 91, 70};
        Scanner sc = new Scanner(System.in);

        System.out.println("Array has " + marks.length + " elements (index 0 to " + (marks.length - 1) + ")");
        System.out.print("Enter index to read: ");
        int index = sc.nextInt();

        try {
            System.out.println("Value at index " + index + " is " + marks[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: index " + index + " is not valid for this array.");
            System.out.println("Exception message: " + e.getMessage());
        }
        System.out.println("Program continues normally after the try-catch.");
        sc.close();
    }
}
