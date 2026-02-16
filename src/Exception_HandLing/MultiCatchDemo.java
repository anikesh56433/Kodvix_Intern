package Exception_HandLing;

public class MultiCatchDemo {
    public static void main(String[] args) {

        try {
            String s = null;
            System.out.println(s.length());

        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Handled multiple exceptions");
        }
    }
}
