import java.util.Scanner;
public class PrintSumOfDigit{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the length of Array : ");
int len=sc.nextInt();
int[] array=new int[len];
System.out.println("Enter the Array Elements : ");
for(int i=0;i<len;i++)
{
   array[i]=sc.nextInt();
}
print(array,len);
}
public static void print(int[] array,int len){
int sumOfSingleDigit=0;
int sumOfDoubleDigit=0;
for(int i=0;i<len;i++){
if(array[i]>=0&&array[i]<=9)
{
     sumOfSingleDigit+=array[i];
}
else if(array[i]>=10&&array[i]<=99)
{
    sumOfDoubleDigit+=array[i];   
}
}
System.out.println("Sum of Single Digit Number in the Array : "+sumOfSingleDigit);
System.out.println("Sum of Dobule Digit Number in the Array : "+sumOfDoubleDigit);
}
}



