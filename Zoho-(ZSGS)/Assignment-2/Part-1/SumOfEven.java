import java.util.Scanner;
public class SumOfEven{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the N Value : ");
int n=sc.nextInt();
int sum=0;
int i=0;
while(i<=n)
{    i++;
    if(i%2==0)
    {
    sum+=i;
    }
    else{
    continue;
    }
  
}
System.out.println("The Sum Of Even Number is : "+sum);
}
}