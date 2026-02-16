package Exception_HandLing;


 class NullPointerExceptions {

    public static void main(String[] args) {

        try {
            String name = null;
            System.out.println(name.length());

        } catch (NullPointerException e) {
            System.out.println("Error: Object is null");
        }
    }
}
