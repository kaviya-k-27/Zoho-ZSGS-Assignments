/*3. Write a Java program where you define a class named Employee. Inside the class, define fields to hold an employee’s name, employee ID, designation, and salary.
a. First, create a no-argument constructor that prints a message saying the object has been created, and sets default values for all the fields.
b. Write a parametrized constructor that allows you to set values for all the fields when an object is created.
c. Add another constructor — a copy constructor — that takes an existing employee object and creates a new one with the same values.
In the main method, create:
a. One object using the no-argument constructor,
b. One object using the parametrized constructor,
c. And a third object using the copy constructor.
Finally, display the details of all three employees.*/


public class Employee{
   String emp_name;
   int emp_id;
   String designation;
   int salary;
   public Employee()
   {
    emp_name="Enter the employeeName";
    emp_id=000;
    designation="Employee";
    salary=0;
    display();
   }
   
   public Employee(String emp_name,int id,String des,int rs)
   {
     this.emp_name=emp_name;
     emp_id=id;
     designation=des;
     salary=rs;
     display();
   }
   
   public Employee(Employee emp)
   {
   emp_name=emp.emp_name;
   emp_id=emp.emp_id;
   designation=emp.designation;
   salary=emp.salary;
   display();
   }
   
   
public static void main(String ards[]){
    //default constructor
    System.out.println("No fill the employee Detailed");
    System.out.println("--------------------------");
    Employee emp1=new Employee();
    
    //parameterized constructor
    System.out.println("Inrtialized the empoyee Details :");
        System.out.println("--------------------------");
    Employee emp2=new Employee("Kaviya",101,"Developer",35000);
    
    //copy constructor
    System.out.println("Copy Constructor");
        System.out.println("--------------------------");
    Employee emp3=new Employee(emp2);
    
    
}
public void display()
{
   System.out.println("Employee Name : "+emp_name+"\nEmployee Id : "
   +emp_id+"\nDesignation : "+designation+"\nSalary : "+salary);
}
}
