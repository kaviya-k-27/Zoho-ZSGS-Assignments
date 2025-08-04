/*5. Design a class namedBankAccount that uses the concept of encapsulation. 
The class should have the following private data members: account number, account holder name, and balance.
 Provide public getter and setter methods to access and modify these fields. Also, include a method to deposit and withdraw amount
 ensuring that the balance cannot go negative.
*/

import java.util.Scanner;

public class BankAccount{

     Scanner sc=new Scanner(System.in);
     //encapsulation 
     public static int count=100;
     private String accountNumber;
     private String accountHolderName;
     private double balance=500;
     int currentBalance=0;
     
     
     public BackAccount(){
           setAccountNumber();
           setName();
           setBalance(currentBalance);
     }
          //setter
     public void setAccountNumber()
     {
        this.accountNumber="IOBSU"+count++;
     }
     public void setName(){
        System.out.println("Enter the AccountHolder Name : ");
        this.accountHolderName=sc.nextLine();
     }
     
     public void setBalance(int currentBalance){
          this.balance=balance+currentBalance;
     }
     //getter
     public String getAccountNumber()
     {
        return accountNumber;
     }
     
     public String getaccountHolderName()
     {
        return accountHolderName;
     }
     
     public double getBalance()
     {
        return balance;
     }
     
     
     
     public static void main(String []  args)
     {
        boolean b=false;
        System.out.println("===========Welcome to All==========");
        System.out.println("Bank of IOB");
        System.out.println("
         1.create Account\n
         2.Deposit \n
         3.withdraw\n
         4.ViewBalance\n
         5.Exit");
        System.out.println("\nEnter your choice");
        int choice =sc.nextInt();
        switch(choice)
        {
        case 1:
           
         BankAccount a1=new BankAccount();
         Systen.out.println("Your Account Created......");
         b=true;
         break;
         
         case 2:
            if(b){
               System.out.println("Enter Your Deposit Amount :");
               int c=sc.nextInt();  
               a1.setBalance(c);       
               System.out.println("Successfully Deposited..."+a1.getAccountHolderName());
            }
            else{
                 System.out.println("First Your Created the Account in my Bank");
            }
            break;
          case 3:
              if(!b){
                     System.out.println("\nFirst Your Created the Account in my Bank");
                    }
               else if(balance<=500){
                       System.out.println("\nYour not withdraw the amount");
                  }
               System.out.println("\nEnter your withdraw Ammount");
                      int w=sc.nextInt();
               balance=balance-w;
               break;
           case 4:
              System.out.println("Thank you Again Use Me....");
            break;
           default:
            System.out.println("Enter the valid options");
        }
       
     }
}
