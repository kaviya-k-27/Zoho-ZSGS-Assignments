//class Ticket 
package Travel.Booking;
public class Ticket{
      protected int ticketId;
      protected String destination;
      protected double fare;
      protected String ticketDate;
      protected String name;
      
      public Ticket(int ticketId,String destination,double fare,String ticketDate,String name){
      
      this.ticketId=ticketId;
      this.destination=destination;
      this.fare=fare;
      this.ticketDate=ticketDate;
      this.name=name;
      display();
      }
      
      void display(){
      System.out.println("\n-----------------------------------------------------------------------------------------");
      System.out.printf("%-20s%-20s%-20s%-20s%-20s\n","User Name ","Ticket Id ","Destination","Fare ","Date");
      System.out.printf("%-20s%-20s%-20s%-20s%-20s\n","--------","--------","--------","--------","--------");
      System.out.printf("\n%-20s%-20d%-20s%-20s%-20s\n",name,ticketId,destination,fare,ticketDate);
      System.out.println("-----------------------------------------------------------------------------------------");
}
}
