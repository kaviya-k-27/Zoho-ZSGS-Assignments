/*3. Design a class  Employee with private data members:
 employee ID, name, designation, department, and monthly salary. 
Use proper getter and setter methods to access and update these fields. 
Add a method to calculate and return the annual salary of the employee.*/

import java.util.Scanner;
public class EmpEncapsulation{

    // private DataMember
    private static int count=0;
    private int employeeId;
    private String empName;
    private  String designation;
    private String department;
    double monthlySalary;

public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     EmpEncapsulation emp1=new EmpEncapsulation();  
     emp1.setEmpName("kaviya");
     emp1.setEmployeeId(count++);
     emp1.setDesignation("SoftwareDeveloper");
     emp1.setDepartment("CRM");
     emp1.setMonthlySalary(35000); 
     emp1. display();   
}


  //setter
  void setEmpName(String name){
    empName=name;
  }
  void setEmployeeId(int id){
     employeeId=id;
  }
  void setDesignation(String des){
    designation=des;
  }
  void setDepartment(String dept){
    department=dept;
  }
  void setMonthlySalary(double salary){
     monthlySalary=salary;
  }


  //getter
   
  String getEmpName(){
    return empName;
  }
  int getEmployeeId(){
     return employeeId;
  }
  String getDesignation(){
    return designation;
  }
  String getDepartment(){
    return department;
  }
  double getMonthlySalary(){
    return monthlySalary;
  }

  void display(){
   System.out.println("================Employee Details==============");
   System.out.printf("%-20s %-20s  %-20s %-20s %-20s\n","EmployeeName","EmployeeId",
   "Designation","Department","Monthly Salary");
   System.out.printf("%-20s %-20s  %-20s %-20s %-20s\n",empName,employeeId,
   designation,department,monthlySalary);
   
    System.out.println("\nAnnual Salary of Employeee : "
    +calculateSalary());
  }
 

  double calculateSalary(){
   return 12*monthlySalary;
  }

}