package Week1;



class Parents {

    public void sound(){
        System.out.println("Bho Bho");
    }

}

class Child extends Parents{
    public void sound(){
        System.out.println("meau meau");
    }
}


public class Method_OverRiding {

    public static void main(String args[])
    {

       Parents p1 = new Child();
       p1.sound();

    }



}
