package Week1.encapsulation;

class Student {
    private int id ;
    private String name  ;


    public void set(int id){
        this.id= id ;
    }

    public void set_name(String name){
        this.name = name ;
    }


    public int get_id()
    {
        return id ;
    }
    public String get_name(){
        return name ;
    }
}


public class Data_Hiding {


    public static void main(String args[])
    {
        Student s = new Student();
        s.set(1);
        s.set_name("Ram");


        System.out.println(s.get_id());
        System.out.println(s.get_name());

    }

}
