import Arithmetic.Calculator;
import Stringutils.StringMethod;
import java.util.Scanner;
public class Package{
public static void main(String[] args){
     Calculator c=new Calculator();
     StringMethod s=new StringMethod();
     System.out.println("Packages Practice : ");
     
     //get input 
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the Value 1: ");
     int a=sc.nextInt();
     System.out.println("Enter the Value 2: ");
     int b=sc.nextInt();
     
     //arithmetic 
     System.out.println("\n Arithmetic Operation");
     System.out.println("...SUM...");
     System.out.println("The Sum Of "+a+" and  " +b +" is : "+c.add(a,b));
     System.out.println("...SUB...");
     System.out.println("The Sub Of "+a+" and  " +b +" is : "+c.sub(a,b));
     System.out.println("...MUL...");
     System.out.println("The Mul Of "+a+" and  " +b +" is : "+c.mul(a,b));
     System.out.println("...DIV...");
     System.out.println("The Div Of "+a+" and  " +b +" is : "+c.div(a,b));
     System.out.println("...MUD...");
     System.out.println("The Mud Of "+a+" and  " +b +" is : "+c.mod(a,b));
     
     //string:
     System.out.println("\nString Operations");
     System.out.println("Enter the String str1 : ");
     String str1=sc.next();
     //sc.nextLine();
     System.out.println("Enter the String str2 : ");
     String str2=sc.next();
     System.out.println("Concate of two String : "+s.concat(str1,str2));
     System.out.println("To find the length of the String : "+s.findLen(str1));
     System.out.println("Reverse a String : "+s.stringReverse(str1));
}
}
