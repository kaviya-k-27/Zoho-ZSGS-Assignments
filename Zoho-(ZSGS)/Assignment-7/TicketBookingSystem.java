/*5. Develop a Java application for a Ticket Booking System that allows users to book tickets for different 
types of transportation modes such as Bus, Train, and Flight. Define a common interface or abstract class
``Ticket with a methodbookTicket() that each transportation mode must implement differently. Create classes
``BusTicket,TrainTicket, and``FlightTicket that extend the abstract class or implement the interface. 
Demonstrate runtime polymorphism by calling the bookTicket() method using a reference of the base class/interface*/
import java.util.Scanner;
public class TicketBookingSystem
{  
  
  public static void main(String[] args)
  {
   Scanner sc=new Scanner(System.in);
   System.out.println("============TicketBooking System============");
   System.out.println("Enter Your name : ");
   String name=sc.next();
   System.out.println("Enter the Source to Destination : ");
   String source=sc.next();
   System.out.println("to");
   String destination=sc.next();
   System.out.println("Enter the Number of Tickets :");
   int t=sc.nextInt();
   sc.nextLine();
   System.out.println("==========Select the Transport");
   System.out.println("1.Bus\n2.Train\n3.Flight");
   System.out.println("Enter Your Choice : ");
   int n=sc.nextInt();
   Ticket ticket=null;
   if(n==1){
         ticket=new BusTicket(name,destination);
         ticket.bookTicket();
        
   }
   else if(n==2){
         ticket=new TrainTicket(name,destination);
         ticket.bookTicket();
   }
   else if(n==3){
         ticket=new FlightTicket(name,destination);
         ticket.bookTicket();
   }
   else{
         System.out.println("Enter the valid option\n ThanKYou...");
   }
  
  }
}

interface Ticket
{ 
  int count=101;
  void bookTicket();
}
class BusTicket implements Ticket
{  
  String name;
  String des;
  BusTicket(String name,String des){
  this.name=name;
  this.des=des;
  }
  public void bookTicket()
  {
   System.out.println(name+"	=======> "+"Your Bus TicketId is "+count+" \nBusTicket Booked Successfully....");
   System.out.println(des+"  to reach 5.00PM   Happy Jouney...");
  }
}

class TrainTicket implements Ticket
{
  String name;
  String des;
  TrainTicket(String name,String des){
  this.name=name;
  this.des=des;
  }
  public void bookTicket()
  {
   System.out.println(name+"	=======> "+"Your Train TicketId is "+count+"  \nTrainTicket Booked Successfully....");
   System.out.println(des+"  to reach 5.00PM    Happy Jouney...");
  }
}

class FlightTicket implements Ticket
{
  String name;
  String des;
  FlightTicket(String name,String des){
  this.name=name;
  this.des=des;
  }
  public void bookTicket()
  {
   System.out.println(name+"	=======> "+"Your Flight TicketId is "+count+"  \nFlightTicket Booked Successfully....");
   System.out.println(des+"  to reach 5.00PM   Happy Jouney...");
  }
}