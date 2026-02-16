package Week1.encapsulation;


import java.nio.file.AccessMode;
import java.util.Scanner;

class Account {

    private int balance ;

    public int get_balance(){
        return balance;
    }

    public void deposit(int amount){
        if(amount>0){
            balance+= amount;
        }
       System.out.println(amount  + " is Deposit in your Account")  ;
    }

    public void  withdraw(int amount){
        if(amount <0 )
        {
            System.out.println("Invalid Amount") ;
        }
        else if(balance<amount){
            System.out.println("Insufficiant Ammount ") ;
        }
        else{
            balance = balance-amount ;
            System.out.println("Ammout Withdraw SuccussFully") ;
        }
    }

}




public class Bank {

public static void main(String args[]){

    Scanner sc= new Scanner(System.in);




    Account ac = new Account() ;
    System.out.println("Press 0 to Deposit amount");
    int c= sc.nextInt();
    System.out.println("Enter amount") ;
    int amout = sc.nextInt();
    if(c==0){

        ac.deposit(amout);
    }
    System.out.println("Press 1 to Check balance") ;
    int a =sc.nextInt();
    if(a==1){
        int balance = ac.get_balance();
        System.out.println(balance) ;
    }
    System.out.println("Press 2 to withdraw") ;
    int with_amount= sc.nextInt();
    int b =sc.nextInt();
    if(b==2){
         ac.withdraw(with_amount);
    }







}

}
