import java.util.Scanner;
public class PrimeNumA2{
public static void main(String args[]){
int n=10;
int[] a=new int[n];
Scanner sc=new Scanner(System.in);
System.out.println("Enter the 10 Element : ");
int sum=0;
for(int i=0;i<n;i++){
     a[i]=sc.nextInt();
}
System.out.println("The prime Numbers are : ");

for(int i=0;i<a.length;i++){
    boolean b=true;
     for(int j=2;j<=a[i]/2;j++){
          if(a[i]%j==0){
              b=false;
              break;
          }
     }
if(b){
   System.out.println(a[i]);
}
}
}
}