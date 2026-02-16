package Exception_HandLing;

public class NumberFormateExcep {

    public static void main(String[] args) {

        try {
            String num = "abc";
            int n = Integer.parseInt(num);

            System.out.println(n);

        } catch (NumberFormatException e) {
            System.out.println("Error Invalid number format");
        }
    }

}
