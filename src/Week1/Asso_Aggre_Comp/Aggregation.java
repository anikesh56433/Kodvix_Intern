package Week1.Asso_Aggre_Comp;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Teachers{

    String t_name  ;

    Teachers(String t_name){
        this.t_name= t_name;
    }


}


class Department{

    String dept ;
    List<Teacher> teachers ;

    Department(String dept ,List<Teacher> teachers ){
        this.dept = dept ;
        this.teachers = teachers ;
    }

    public void display(){
        System.out.println(dept+ " Department ") ;

        for(Teacher  name : teachers){
            System.out.println(name.name) ;
        }
    }



}

public class Aggregation {

    public static void main(String args[])
    {
        Teacher t = new Teacher("Anikesh") ;
        Teacher t1 = new Teacher("Priya") ;
        Teacher t2 = new Teacher("Gori") ;

        List<Teacher> l = new ArrayList<>();

        l.add(t);
        l.add(t1);
        l.add(t2);

        Department d = new Department("CSE",l) ;
        d.display();

    }

}
