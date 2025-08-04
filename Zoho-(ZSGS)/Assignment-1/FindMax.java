import java.util.Scanner;
public class FindMax{
public static void main(String ard[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter value 1 : ");
int num1=sc.nextInt();
System.out.println("Enter value 2 : ");
int num2=sc.nextInt();
System.out.println("The Max Value : "+((num1>num2)?num1:num2));
}
}
