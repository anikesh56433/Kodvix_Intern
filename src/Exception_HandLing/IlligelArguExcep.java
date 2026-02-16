package Exception_HandLing;

public class IlligelArguExcep {
    public static void main(String[] args) {

        try {
            Thread t = new Thread();
            t.setPriority(5);
            System.out.println(t);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid argument value");
        }
    }
}
