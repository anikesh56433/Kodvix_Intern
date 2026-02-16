package Week1;

public class Method_OverLoading {


    int  add()
    {
        int a = 10 ;
        int b= 20 ;
        return a+b;
    }
    int  add(int a)
    {

        int b= 20 ;
        return a+b;
    }
     public float  add(float b ,int a)
    {
        return a+b;
    }
   private  float  add(int b,float a )
    {
        return a+b;
    }


    public static void main(String args[])
    {

     Method_OverLoading m1 =new Method_OverLoading() ;
        int add = m1.add();
        int add1 = m1.add(1);
        float add2 = m1.add(2.1f, 2);
        float add3 = m1.add(1, 2.2f);

        System.out.println(add + " "+ add1+" "+ add2 +" "+ add3);


    }
}
