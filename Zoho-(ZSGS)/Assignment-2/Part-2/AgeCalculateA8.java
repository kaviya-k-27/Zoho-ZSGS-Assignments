import java.util.Scanner;
public class AgeCalculateA8{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int[] age=new int[10];
System.out.println("Enter the 10 People Ages are : ");
int lessThan18=0;
int between18to60=0;
int greaterThan60=0;
for(int i=0;i<10;i++)
{
  age[i]=sc.nextInt();
  if(age[i]<18&&age[i]>=0)
  {
  lessThan18++;
  }
  else if(age[i]>=18&&age[i]<=60)
  {
   between18to60++;
  }
  else if(age[i]>60)
  {
  greaterThan60++;
  }
}
System.out.println("The Number of lessThan 18 people is "
+lessThan18
+"\nBetween 18 to 60 people is "
+between18to60 
+"\nGreater than60 people is "
+greaterThan60);
}
}