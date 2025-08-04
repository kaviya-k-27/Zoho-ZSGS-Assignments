/*7. Design a calculator application using Java Inheritance.
‌
Create the following class hierarchy:
‌
--->BasicCalculator (Base class):
Implement at least three basic arithmetic methods, such as:
‌
--->add(int a, int b)
--->subtract(int a, int b)
--->multiply(int a, int b)
--->divide(int a, int b)
‌
--->AdvancedCalculator (Inherits from BasicCalculator):
Add 3 to 4 advanced mathematical operations, such as:
‌
--->power(int base, int exponent)
--->modulus(int a, int b)
--->squareRoot(double number)
‌
--->ScientificCalculator (Inherits from AdvancedCalculator):
Add scientific functions, such as:
‌
--->sin(double angle)
--->cos(double angle)
--->log(double value)
--->exp(double value)
* Demonstrate the use of inheritance by creating an object of ScientificCalculator and calling methods from all three levels of the class hierarchy.
* Use appropriate access specifiers and method overrides where required.
* Add a main() method to test all operations.*/



import java.util.Scanner;
public class BasicCalculator
{
public static void main(String arg[])
{ 
   //Scanner sc =new Scanner(System.in);
   //sc.close();
   scientific bc=new scientific();
   bc.add(5,5);
   bc.subtract(5,7);
   bc.multiply(2,3);
   bc.divide(6,3);
   bc.power(2,3);
   bc.modulus(10,2);
   bc.squareRoot(6);
   bc.sin(30);
   bc.cos(40);
   bc.log(10);
   bc.exp(3);

}
  void add(int a,int b){
  System.out.println("\nPerformed the Basic Arithmatic Operation : ");
  System.out.println("------------------------------------");
  System.out.println("Sum of a and b is : "+(a+b));    
  }
  void divide(int a,int b){
  if(b==0){
   System.out.println("By Zero");
  }
  else{
  System.out.println("Divide of a and b is : "+(a/b));   
  } 
  }
  void subtract(int a, int b){
  System.out.println("Subtract of a and b is : "+(a+b));    
  }
  void multiply(int a, int b){
  System.out.println("Multiply of a and b is : "+(a*b));    
  }
}


class AdvancedCalculator extends BasicCalculator{
  void add(int a,int b){
  System.out.println("AdvancedCalculator added ");
    super.add(9,1);
  }
    void power(int b,int e){
      System.out.println("\nPerformed the Advanced  Operation : ");
      System.out.println("------------------------------------");
       int res=1;
       for(int i=0;i<e;i++)
       {
          res*=b;
       }
      System.out.println("Power of a and b is : "+res);
    }
    void modulus(int a, int b)
    {
     System.out.println("Modulus of a and b is : "+(a%b));
    }
    void squareRoot(double number){
     System.out.println("The SquareRoot  is : "+Math.sqrt(number));
    }
}

class scientific extends  AdvancedCalculator {
 
    public void sin(double angle) {
        System.out.println("\nPerformed the Scientific Operations : ");
        System.out.println("------------------------------------");
        System.out.println( "Sin : "+Math.sin(Math.toRadians(angle)));
    }

    public void cos(double angle) {
       System.out.println( "Cos : "+Math.cos(Math.toRadians(angle)));
    }

    public void log(double value) {
        if (value <= 0) {
            System.out.println("Error: Logarithm of non-positive number.");
        }
       System.out.println( "Log : "+Math.log(value));
    }
       public void exp(double value) {
        System.out.println( "Exp : "+ Math.exp(value));
    }



}