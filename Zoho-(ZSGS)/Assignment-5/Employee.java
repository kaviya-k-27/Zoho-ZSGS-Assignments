/*3. Create a Java application to manage employees in a company. Define a base class Employee with a method calculateSalary(). 
Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary() method based on their working type.*/


public class Employee{
   static int count=1;
   String empName;
   int empId;
   String phoneNo;
public Employee(String name,int id,String phone)
{
    empName=name;
    empId=id;
    phoneNo=phone;
}
public static void main(String[] args){

   FullTimeEmployee  emp1=new FullTimeEmployee ("kaviya",count++,"98765645345",500,28);
   emp1.calculateSalary();
   PartTimeEmployee  emp2=new PartTimeEmployee ("shiva",count++,"98765645231",355,25);
   emp2.calculateSalary();  
}

/*void calculateSalary()
     {
      System.out.println("Choice your Employee ");
     }*/
}


//FullTimeEmployee
class FullTimeEmployee extends Employee
{
   int perDaySalary;
   int attendDays;
   public FullTimeEmployee(String name,int id,String contact ,int perDay,int attend){
   super(name,id,contact);
   perDaySalary=perDay;
   attendDays=attend;
   //displayInfo();
   }
     void calculateSalary(){
     System.out.println("Employee Name : "+this.empName+"\nEmployee Id : "+this.empId+"\nContactNo : "+this.phoneNo);
      System.out.println("FullTime Employee Salary : "+(perDaySalary*attendDays));
      System.out.println("==================================");
}
}


//PartTimeEmploye

class PartTimeEmployee extends Employee
{
   int perDaySalary;
   int attendDay;
   public PartTimeEmployee(String name,int id,String contact ,int perDaySalary,int attendDay)
   {  
     super(name,id,contact);
     this.perDaySalary=perDaySalary;
     this.attendDay=attendDay;
     //displayInfo();
   }
   
   void calculateSalary(){
      System.out.println("Employee Name : "+this.empName+"\nEmployee Id : "+this.empId+"\nContactNo : "+this.phoneNo);
      System.out.println("PartTime Employee Salary : "+(perDaySalary*attendDay));
       System.out.println("==================================");
}
}
