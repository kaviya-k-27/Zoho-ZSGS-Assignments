import java.util.Scanner;
public class FindGrade{
public static void main(String[] args){
System.out.println("To find Grade using if condition : ");
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Percentage(%) : ");
int percentage=sc.nextInt();
if(percentage>=85&&percentage<=100){
System.out.println("Your Grade is A");
}
else if(percentage>=70){
System.out.println("Your Grade is B");
}
else if(percentage>=50){
System.out.println("Your Grade is C");
}
else{
System.out.println("Your Fail");
}


System.out.println("To find Grade using Switch Statement : ");
System.out.println("Enter the Mark(%) :");
int mark=sc.nextInt();
switch(mark/10){
case 10:
case 9:
case 8:
    System.out.println((mark>=85)?"Your Grade is A ":"Your grade is B");
    break;
case 7:
    System.out.println("Your grade is B");
break;
case 6 :
case 5 :
System.out.println("Your grade is C");
break;
default:
     System.out.println("Your Fail");


}
}
}