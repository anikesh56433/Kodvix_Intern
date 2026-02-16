package Exception_HandLing;

public class NestedTryDemo {
    public static void main(String[] args) {

        try {
            System.out.println("Outer try");

            try {
                int a = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: Divide by zero");
            }

            int[] arr = {1,2};
            System.out.println(arr[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Invalid index");
        }
    }
}
