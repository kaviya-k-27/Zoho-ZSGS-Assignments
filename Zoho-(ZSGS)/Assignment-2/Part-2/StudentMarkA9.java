import java.util.Scanner;
import java.util.Arrays;
public class StudentMarkA9{
public static void main(String args[]){

Scanner sc=new Scanner(System.in);
System.out.println("Enter the Number Of Student : ");
int n=sc.nextInt();

//to get the rollNumber store in Array;
int[] rollNo=new int[n];

// get the mark in 3 subject
int[][] marks=new int[n][3];


int [] total=new int[n];
float[] average=new float[n];

for(int i=0;i<n;i++)
{
 System.out.println("Enter the Student  :  "+(i+1));
 System.out.println("Roll Number :");
 rollNo[i]=sc.nextInt();
  int sum=0,avg=0;
 for(int j=0;j<3;j++){
       System.out.print("Subject  "+(j+1)+" :");
         marks[i][j]=sc.nextInt();
         sum+=marks[i][j];
 }
  total[i]=sum;
  average[i]=sum/3;
  
}
System.out.printf("%-10s %-10s %-10s%n","Rollno","Total","Average");
System.out.println("------------------------------");
for(int i=0;i<n;i++){
System.out.printf("%-10d %-10d %-10.2f%n",rollNo[i],total[i],average[i]);
}
//System.out.println(Arrays.toString(rollNo));
//System.out.println(Arrays.toString(total));
//System.out.println(Arrays.toString(average));

}
}