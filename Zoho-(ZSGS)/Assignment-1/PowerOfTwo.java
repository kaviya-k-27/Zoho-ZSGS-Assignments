import java.util.Scanner;
public class PowerOfTwo{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the value : ");
int n=sc.nextInt();
if(n<=0){
System.out.println("The Number is Not a power of Two");
return;
}

while(n%2==0){
n=n/2;
}
if(n==1){
System.out.println("The Number is a power of Two");
}
else{
System.out.println("The Number is Not a power of Two");
}
}}
