package Week1;

import java.net.InterfaceAddress;





abstract class Test implements Runnable{

     protected String companyName = "TCS" ;
     abstract void show();
}

class Demo extends Test{

    void show()
    {
        System.out.println("Mathod is Overided ");
        System.out.println(companyName);

    }

    @Override
    public void run() {

    }
}


public class Abstract_Class {




    public static void main(String args[])
    {

        Test t1  = new Demo() ;
        t1.show();

    }
}
