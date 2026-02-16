package Week1.Asso_Aggre_Comp;

class Engine{

    Engine()
    {
        System.out.println("Engine Has Been Started") ;
    }

}

class Car{

    Engine engine ;

    Car(){
        engine = new Engine();
    }

    public  void start()
    {
        System.out.println("Car Started");
    }
}

public class Composition {

    public static void main(String args[]){

        Car c1 = new Car() ;
        c1.start();
    }

}
