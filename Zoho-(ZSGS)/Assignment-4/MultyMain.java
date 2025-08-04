/*4.Write a program to illustrate that Classes cannot be used for multiple Inheritance.*/
public class MultyMain{
  public static void main(String args[])
  {
   child ch=new Chid();
   ch.print();
  }
}
  
class ParentDad{

}
class ParentMom{

}
class child extends ParentDad,ParentMom{
      void print(){
       System.out.println("Child Class : ");
      }
}


/*
MultyMain.java:16: error: '{' expected
class child extends ParentDad,ParendMom{
                             ^
1 error*/