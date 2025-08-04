import java.util.Scanner;
public class DecimalToBinary{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the N Value : ");
int n=sc.nextInt();
String str="";
while(n!=0){
str=n%2+str;
n=n/2;
}
System.out.println("The Binary Value is : "+str);
}}