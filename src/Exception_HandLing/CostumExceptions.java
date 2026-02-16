package Exception_HandLing;

import java.util.Scanner;

public class CostumExceptions {

      public static void checkAge(int age) throws NotEligbleForVoteException
      {
        if(age <18)
        {
            throw  new NotEligbleForVoteException("Not Allow For vote");
        }
        System.out.println("You Can Vote ") ;
      }

    public static void main(String args[])
    {
        System.out.println("Enter your age ") ;
        Scanner  sc = new Scanner(System.in);
        int age =sc.nextInt() ;
        try {
            checkAge(age);
        }
        catch (NotEligbleForVoteException e){
            System.out.println(e.toString()) ;
        }

    }
}
