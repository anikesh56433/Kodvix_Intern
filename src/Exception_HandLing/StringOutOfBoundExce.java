package Exception_HandLing;

public class StringOutOfBoundExce

{
    public static void main(String[] args) {

        try {
            String str = "Java";
            System.out.println(str.charAt(10));

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error String index out of range");
        }
    }
}
