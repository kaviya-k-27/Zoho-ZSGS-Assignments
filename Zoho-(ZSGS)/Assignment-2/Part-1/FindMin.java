import java.util.Scanner;
public class FindMin{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the 1st Value : ");
int a=sc.nextInt();
System.out.println("Enter the 2nd Value : ");
int b=sc.nextInt();
System.out.println("Enter the 3rd Value : ");
int c=sc.nextInt();
if(a<b&&a<c){
System.out.println("The Minimum Value is : "+a);
}
else if(b<c&&b<a){
System.out.println("The Minimum Value is : "+b);
}
else{
System.out.println("The Minimum Value is : "+c);
}

}}