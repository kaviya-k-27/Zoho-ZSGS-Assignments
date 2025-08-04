/*6. Write a program that would print the information (name, year of joining, salary, address) of three employees by creating a class named 'Employee'. The output should be as follows:
Name Year of joining Address
Robert 1994 64C- WallsStreat
Sam 2000 68D- WallsStreat
John 1999 26B- WallsStreat
Can use format method to format the above said output.*/

public class EmpFormat{
String Emp_name;
int YearOfJoin;
int Salary;
String address;
public EmpFormat(String name,int year,int salary ,String add)
{
     Emp_name=name;
     YearOfJoin=year;
     Salary=salary;
     address=add;
     display();
}

public static void main(String ...e){
     System.out.println("Employee Details (Formated) : ");
    System.out.println("-------------------------------------");
  EmpFormat emp1=new EmpFormat("Kaviya K",2024,10000,"Bharathiyar Street");
    EmpFormat emp2=new EmpFormat("Shiva",2027,10000,"Bhiyar Street");
      EmpFormat emp3=new EmpFormat("Bharath K",2023,10000,"Main Street");
}
void display(){

    System.out.printf("%-12s %-12d%-12d %-12s%n",Emp_name,YearOfJoin,Salary,address);
}

}
