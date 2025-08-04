import java.util.Scanner;
public class IdenticalOrNotA5{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the 1st charArray length : ");
int len1=sc.nextInt();
System.out.println("Enter the 2nd charArray length : ");
int len2=sc.nextInt();
if(len1!=len2){
System.out.println("The Two Char Array is Not Identical");
return;
}
System.out.println("Enter the  Elements of Array1 : ");
char[] Array1=new char[len1];
for(int i=0;i<len1;i++){
   Array1[i]=sc.next().charAt(0);
}
System.out.println("Enter the Elements of Array2 : ");
char[] Array2=new char[len1];
for(int i=0;i<len2;i++){
   Array2[i]=sc.next().charAt(0);
}
boolean check=true;
for(int i=0;i<len1;i++){
if(Array1[i]!=Array2[i]){
    check=false;
}
}
if(check){
System.out.println("The Two Char Array is Identical");
}
else{
System.out.println("The Two Char Array is Not Identical");
}
}
}