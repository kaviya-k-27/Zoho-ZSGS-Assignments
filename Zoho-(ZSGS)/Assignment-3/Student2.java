public class Student2{

String name;
int rollNo;
long phoneNumber;
String address;

Student2(String str,int rollNo,long phone,String adr)
{

this.name=str;
this.rollNo=rollNo;
this.phoneNumber=phone;
this.address=adr;

}

public static void main(String ...q){
     System.out.println("Student Display : ");
      Student2 std1=new Student2("Kaviya",101,9876543217l,"Bharathiyar Street");
      std1.display();
      Student2 std2=new Student2("Shiva",102,932468217l,"main Street");
      std2.display();
    
}

public void display()
{
   System.out.println("Student Name : "+name+"\nRollNo : "
   +rollNo+"\nPhone Number : "+phoneNumber+"\nAddress : "+address);
}
}

