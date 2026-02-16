package Week1;


interface X {

    int a =10  ;

    void run();

    static void aa()
    {
        System.out.println("In X static method") ;
    }


}

interface Y  extends X{

    void go();

}
class AA implements Y{


    @Override
    public void go() {
      System.out.println("Go in");
    }

    @Override
    public void run() {
        System.out.println("Run in");
    }
}







public class InterFace2 {

    public static void main(String args[])
    {
        Y a = new AA();
        a.go();
        a.run();
        X.aa();
        System.out.println(X.a);
    }
}
