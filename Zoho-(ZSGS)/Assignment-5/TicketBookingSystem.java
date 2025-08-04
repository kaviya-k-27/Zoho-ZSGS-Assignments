/*4. Design a Java Ticket Booking System using polymorphism where Bus, Train, 
and Flight tickets share a common method but implement booking differently.*/

import java.util.Scanner;
public class TicketBookingSystem{

    //variable declaration
    public static int count=1;
    String passengerName;
    int passengerId;
    String from;
    String To;
    String Date;
    //int price;
    int numberOfTicket;

    Scanner sc=new Scanner(System.in);

   public static void main(String[] args){

    Scanner sc1=new Scanner(System.in);
    int choice;
   System.out.println("\n=====Welcome to My TicketBooking Page=====");
   do{
      System.out.println("\n1. Bus");
      System.out.println("2. Train");
      System.out.println("3. Flight");
      System.out.println("4. Exit");
      System.out.println("\nChoice your Booking Option (1 to 4) : ");
      choice =sc1.nextInt();
      switch(choice){
      case 1 :
             TicketBookingSystem b=new Bus(); 
             b.display();
             break;
      case 2 :
             TicketBookingSystem t=new Train(); 
             t.display();
            break;
      case 3 :
            TicketBookingSystem f=new Flight(); 
            f.display();
           break;
      case 4:
             TicketBookingSystem book=new TicketBookingSystem(); 
             book.display();
            break;
     default :
       System.out.println("Enter the Valid Choice...");
         
     }   
     }while(choice<4);
  }

// display()

   void display()
   {
   System.out.println("Thank you for Visiting...");
   System.out.println("=====================================");
   }
}



//bus

class Bus extends TicketBookingSystem {
    Bus(){
     getInput();
    }
    void getInput(){
      System.out.println("\n=======Bus Ticket Booking Page=======\n");
      System.out.println("Enter the PassengerName : ");
      passengerName=sc.nextLine();
      System.out.println("PassengerId : "+count);
      passengerId=count++;
      System.out.println("Enter the Starting place (From): ");
      from=sc.nextLine();
      System.out.println("Enter the Reaching place (To): ");
      To=sc.nextLine();
      System.out.println("Enter the Date (DD-MM-YYYY): ");
      Date=sc.nextLine();    
      System.out.println("Enter the NumberOfTickets: ");
      numberOfTicket=sc.nextInt();
    }
    void display()
   {
   System.out.println("Bus Ticket Booked Successfully for ..."+passengerName);
   System.out.println("==========================================");
   }
}

//train

class Train extends TicketBookingSystem{
     Train(){
     getInput();
    }
    void getInput(){
     System.out.println("\n=======Train Ticket Booking Page=======\n");
      System.out.println("Enter the PassengerName : ");
      passengerName=sc.nextLine();
      System.out.println("PassengerId : "+count);
      passengerId=count++;
      System.out.println("Enter the Starting place (From): ");
      from=sc.nextLine();
      System.out.println("Enter the Reaching place (To): ");
      To=sc.nextLine();
      System.out.println("Enter the Date (DD-MM-YYYY): ");
      Date=sc.nextLine();    
      System.out.println("Enter the NumberOfTickets: ");
      numberOfTicket=sc.nextInt();
    }
    void display()
   {
   System.out.println("Train Ticket Booked Successfully for ..."+passengerName);
   System.out.println("==========================================");
   }
}

//flight

class Flight extends TicketBookingSystem{
     Flight(){
     getInput();
    }
    void getInput(){
      System.out.println("\n=======Flight Ticket Booking Page=======\n");
      System.out.println("Enter the PassengerName : ");
      passengerName=sc.nextLine();
      System.out.println("PassengerId : "+count);
      passengerId=count++;
      System.out.println("Enter the Starting place (From): ");
      from=sc.nextLine();
      System.out.println("Enter the Reaching place (To): ");
      To=sc.nextLine();
      System.out.println("Enter the Date (DD-MM-YYYY): ");
      Date=sc.nextLine();    
      System.out.println("Enter the NumberOfTickets: ");
      numberOfTicket=sc.nextInt();
    }
    void display()
   {
   System.out.println("Flight Ticket Booked Successfully for ..."+passengerName);
   System.out.println("==========================================");
   }
}