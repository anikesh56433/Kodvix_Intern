package Week1.Asso_Aggre_Comp;


class Teacher {

    String name  ;

    public Teacher(String name)
    {
        this.name = name ;
    }
}


class Student {

    String name  ;
    Teacher teacher  ;

    public Student(String name , Teacher teacher){
        this.name= name;
        this.teacher = teacher;
    }

    public void coating()
    {
        System.out.println(name+ " Is Student of :"+ teacher.name);
    }



}
public class Assosiation {

public static void main(String args[])
{
   Teacher t1 = new Teacher("Anieksh") ;
   Student s1 = new Student("Naman", t1) ;
   s1.coating();

}

}
