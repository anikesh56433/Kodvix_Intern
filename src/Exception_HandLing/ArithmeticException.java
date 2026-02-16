package Exception_HandLing;

 class ArithmeticExceptions {

    public static void main(String args[]){

        int a =10  ;
        int b= 0 ;

        try {
             int d = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

    }
}
