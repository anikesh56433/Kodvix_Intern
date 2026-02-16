package Week1;

interface  A {
    void show() ;


}
interface B {
    void run();
}

  class Test1 implements B,A{

    @Override
    public void run() {
        System.out.println("run Form B");
    }

    @Override
    public void show() {
     System.out.println("Show from A");
    }


}





public class Interfaces {

 public static void main(String args[]){

     Test1 a1 = new Test1();
     a1.show();
     a1.run();

 }


}
