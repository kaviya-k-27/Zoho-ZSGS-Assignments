import java.util.Scanner;
public class Explicit{
public static void main(String arg[]){
System.out.println("Explicit Type Casting : ");
System.out.println("when assigning a value of a larger data type to a smaller data type(int to float)");
System.out.println("----------------------------------");
//to get the two value
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Game Total Score ");
int gameScore=sc.nextInt();
System.out.println("Enter the User Total Score ");
int userScore=sc.nextInt();
System.out.println("precise decimal results % ");
float winningScore=(float)userScore/gameScore*100;
System.out.println(winningScore+"%");
}
}
