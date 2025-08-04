/*4. Design the Vehicle class that stores information about a vehicle such as its vehicle ID, brand name, and price, such that it can internally keep track of how many vehicles have been created so far, without requiring manual counting from outside the class.*/

public class Vehicle
{
static int count=0;
String v_id;
String brand;
long price;
{
   count++;
}

public Vehicle(String n,String b,long p)
{
   v_id=n;
   brand=b;
   price=p;
   display();
}
public static void main(String[] args)
{
    Vehicle car=new Vehicle("C01","Honda",600000000l);
    Vehicle bus=new Vehicle("B01","ClgBus",90l);
    Vehicle cycle=new Vehicle("BC01","ByCycle",10000000l); 
    System.out.println("The Number of vehicle is Registed : "+count);
}
public  void display()
{
   System.out.println("Vehicle Id : "+v_id+"\nVehicle Brand : "+brand+"\nVehicle Price  :"+price);
   System.out.println("-------------------------------");
}

}
