import java.util.Scanner;
public class EqualOrNot{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the value 1 : ");
int a=sc.nextInt();
System.out.println("Enter the value 2 : ");
int b=sc.nextInt();
int result=a^b;
switch(result){
case 0:
   System.out.println("The value of a&b is equal");
   break;
default :
   System.out.println("The value of a&b is not Equal ");
}
}
}
