/*2. Design a Payment Gateway System using an interface named PaymentMethod with a method pay(double amount). 
Implement this interface in different classes like CreditCardPayment, DebitCardPayment, and UPIPayment. 
Write a main class where you can accept payment using different methods. */

import java.util.Scanner;
public class Payment{
    public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("...Payment Gateway System...");
     System.out.println("Enter the payment amount : ");
     double amount=sc.nextDouble();
     System.out.println("   Select your Payment Method");
     System.out.println("	1.CreditCard Payment\n	2.Debitcard Payment\n	3.UPIPayemt\n	4.Exit");
     System.out.println("Enter Your Choice : ");
     int choice=sc.nextInt();
     PaymentMethod payment=null;
     switch(choice)
     {
         case 1:
              payment =new CreditCardPayment();
              break;
         case 2:
              payment =new DebitcardPayment();
              break;
         case 3:
              payment =new UPIPayment();
              break;
         case 4:
              System.out.println("<<<...Exits SuccessFully...>>>");
              break;
         default:
             System.out.println("Enter the Valid Option");
     }
     if(payment!=null){
           payment.pay(amount);
     }
    else if(choice!=4){
        System.out.println("You check the Payment option\nThankYou...");
    }
           
    }
}


interface PaymentMethod
{ 
   void pay(double amount);
}

class CreditCardPayment implements PaymentMethod
{
    public void pay(double amount)
    {
    System.out.println("CreditCardPayment Successfully for Rs."+amount);
    }
}

class DebitcardPayment implements PaymentMethod
{
   public void pay(double amount)
   { 
   System.out.println("DebitcardPayment  Successfully for Rs."+amount);
    }
}

class UPIPayment implements PaymentMethod
{
   public void pay(double amount)
   {
   System.out.println("UPIPayment  Successfully for Rs."+amount);
    }
}