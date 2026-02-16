package Exception_HandLing;

public class InvalideCastingExcep {

    public static void main(String[] args) {

        try {
            Object obj = "Hello";

            Integer n = (Integer) obj; // wrong casting
            System.out.println(n);

        } catch (ClassCastException e) {
            System.out.println("Error: Invalid type casting");
        }
    }
}
