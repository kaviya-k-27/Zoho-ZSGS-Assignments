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
     private double balance=0;
     //double currentBalance=500;
     
     
     public BankAccount(){
           setAccountNumber();
           setName();
           setBalance(500);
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
     
     public  void setBalance(double currentAmount){
         balance+=currentAmount;
     }
     //getter
     public String getAccountNumber()
     {
        return accountNumber;
     }
     
     public String getaccountHolderName()
     {
        return this.accountHolderName;
     }
     
     public double getBalance()
     {
        return balance;
     }
     public double setBalanceWithdraw(double w){
            balance= balance-w;
            return balance;
     }
     
     
     public static void main(String []  args)
     {
       int choice=0;
       Scanner s=new Scanner(System.in);
        BankAccount a1=null;
        System.out.println("===========Welcome to All==========");
        System.out.println("Bank of IOB");
       do{
        System.out.println("\n1.create Account\n2.Deposit \n3.withdraw\n4.ViewBalance\n5.Exit");
        System.out.println("\nEnter your choice");
        choice =s.nextInt();
        switch(choice)
        {
        case 1:    
         a1=new BankAccount();
         System.out.println("Your Account Created......");
         break;   
         case 2:
            if(a1!=null){
               System.out.println("Enter Your Deposit Amount :");
               double c=s.nextInt();  
               a1.setBalance(c);       
               System.out.println("Successfully Deposited...   "+a1.getaccountHolderName());
            }
            else{
                 System.out.println("First Your Created the Account in our Bank");
            }
            break;
         case 3:
            if(a1==null){
                  System.out.println("\nFirst Your Created the Account in our Bank");
                }
             System.out.println("\nEnter your withdraw Amount");
             double w=s.nextInt();
              while(a1.getBalance()>=0){
               if(w<=a1.getBalance()){
                     a1.setBalanceWithdraw(w);
                     System.out.println("\nSuccessFully Completed...\nYourAccount Balance =  "+a1.getBalance());
                     break;
                     }
                     else{
                            System.out.println("Your Enterd the amount is low\nYourAccount Balance is "+a1.getBalance());
                            break;
                     }
                  }
             break;
            case 4 :
                 if(a1==null){
                 System.out.println("\nFirst Your Created the Account in our Bank");break;
                 }
               else{
               System.out.println("Your Current Balance is "+a1.getBalance());
               }
               break;
            case 5:
              System.out.println("Thank you Again Use Me....");
            break;
           default:
            System.out.println("Enter the valid options");
        }
       }while(choice!=5);
       
     }
}
