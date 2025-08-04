/*3. Create a Java application to manage employees in a company. 
Define an abstract class Employee with a method calculateSalary().Then create two subclasses FullTimeEmployee 
and PartTimeEmployee that override calculateSalary() method based on their working type.Demonstrate runtime
polymorphism by calling calculateSalary() on different types of employees using the Employee reference. */

import java.util.Scanner;
abstract class Employee
{
  int amount;
  String name;
  abstract void calculateSalary();
  Employee(int amount,String name){
  this.amount=amount;
  this.name=name;
  }
}


class FullTimeEmployee extends Employee
{
    FullTimeEmployee(int a,String name){
    super(a,name);
    }
    void calculateSalary(){
    System.out.println("Welcome FullTimeEmployee >> "+ name+" \nYour Monthlysalary is "+amount*30);
    }
}


class PartTimeEmployee extends Employee{
    PartTimeEmployee(int a,String name){
    super(a,name);
    }
    void calculateSalary()
    {
    System.out.println("Welcome PartTimeEmployee >> "+ name+" \nYour Monthlysalary is "+amount*30);
    }
}


public class AbstractEmployee
{
   public static void main(String[] args){
   Employee employee=null;
   Scanner sc=new Scanner(System.in);
   System.out.println("===	Employee salary Calculator	===");
   System.out.println("Enter Your Name : ");
   String name=sc.next();
   System.out.println("--------Select Your Employee Type---------");
   System.out.println("1.FullTimeEmployee\n2.PartTimeEmployee\nEnter Your Type :");
   int n=sc.nextInt();
   if(n==1)
   {
    employee=new FullTimeEmployee(500,name); 
   }
   else if(n==2){
   employee=new PartTimeEmployee(300,name); 
   }
   if(employee!=null){
    employee.calculateSalary();
   }
   else{
   System.out.println("Employee Type is Notvalid");
   }
   }
}