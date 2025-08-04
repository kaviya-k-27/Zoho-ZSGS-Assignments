public class Employee{
int emailId;
String name;
String dept;
int salary;
public Employee(int id,String name,String dept,int salary)
{
this.emailId=id;
this.name=name;
this.dept=dept;
this.salary=salary;
}
public static void main(String args[]){
Employee a=new Employee(101,"Kaviya","CSE",10000);
System.out.println("Employee Details : ");
System.out.println("Employee EmailId : "+a.emailId+"  Employee Name : "+a.name+"  Department : "+
a.dept+"  Salary : "+a.salary);
//display(a);

}
/*public static void display(Object obj)
{

System.out.println(" Employee EmailId : "+obj.emailId+"  Employee Name : "+obj.name+" Department : "+obj.dept+"  Salary : "+obj.salary);
return;
}*/
}
