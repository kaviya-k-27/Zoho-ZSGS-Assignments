import java.util.Scanner;
public class SetBit{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Value : ");
int n=sc.nextInt();
int count=0;
while(n>0){
if(n%2==0){
  count++;
  n=n/2;
}
else{
System.out.println(count);
return;
}
}
//str.append(1);
//ystem.out.println(str);
}
}
