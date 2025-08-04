package Travel.User;
import Travel.Booking.Ticket;
import java.util.Scanner;
public class User {

    public static int count=101;
    protected String userName;
    protected int age;
    protected String gender;
    protected String source;
    protected String destination;
    protected String bookingDate;
    
    Scanner sc=new Scanner(System.in);
    public User()
    {
        System.out.println("===========Fill the User Details==========");
        System.out.println("Enter the User Name : ");
        userName=sc.nextLine();
        System.out.println("Enter the age : ");
        age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Gender : ");
        gender=sc.nextLine();
        System.out.println("Enter the Current Source : ");
        source=sc.nextLine();
        System.out.println("Enter your Destination : ");
        destination=sc.nextLine();
        System.out.println("Enter the Booking Date (Ex:DD-MM-YYYY) : ");
        bookingDate =sc.nextLine();
    }
    
    public void ticketBooking(){
          System.out.println("Conform Your Tickets are Booking or not");
          System.out.println("Enter your Choice (Y/N) : ");
          char choice=sc.next().charAt(0);
          if(choice=='y'||choice=='Y'){
                Ticket t =new Ticket(count++,destination,2000,bookingDate,userName);
                System.out.println("\nYour Ticket is Booked");
          }
          else{
             System.out.println("\nThank You for Visiting");
          }
    }
    
}
