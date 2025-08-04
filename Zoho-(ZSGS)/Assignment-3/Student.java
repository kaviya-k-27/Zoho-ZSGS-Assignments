public class Student{
String name;
int rollNo;
public Student(String name,int rollNo){
    this.name=name;
    this.rollNo=rollNo;
}
public Student(){
}
public static void main(String args[]){
      Student a=new Student("john",2);
      System.out.println("Name : "+a.name+" \nRoll No : "+a.rollNo);
      Student std=new Student();
      std.name="Kaviya";
      std.rollNo=12;
      System.out.println("Name : "+std.name+" \nRoll No : "+std.rollNo);
}
}
