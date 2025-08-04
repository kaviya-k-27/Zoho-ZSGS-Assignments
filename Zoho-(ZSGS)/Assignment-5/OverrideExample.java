/*2. Can we override private method, constructor, static method, final method? Illustrate with an example.*/

//private - with in the class no extends the another class and no inheritance

//constructor- constructor always have the same name as the class name 

//static method -no but method hidding

//final -cann't override
public class OverrideExample
{ 
        OverrideExample()
       {
       System.out.println("super class Constructor ");
       }

       public static void main(String args[])
       {
          OverrideExample one=new OverrideExample();
          OverrideExample.display();
          Example2 two=new Example2();
          Example2.display();
         // one.show();
         // two.show();

       }
       private void print()
       {
          System.out.println("private method in main class");
       }


     static void display(){
      System.out.println("Static display() method 1");
     }


    /* final void show() {
        System.out.println("Final method in Parent");
    }*/
}


//sub classs

class Example2 extends OverrideExample
{  


     /* final void show() {
        System.out.println("Final method in Parent");
    }  */


      Example2(){
       System.out.println("Sub class constructor");
      }

      /* private void print()
       {
          System.out.println("private method in sub class");
          //print() has private access in Example2
          two.print();
       }*/
     static void display(){
     System.out.println("Static display() method 2");
     }

}