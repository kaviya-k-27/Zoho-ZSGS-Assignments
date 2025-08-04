import java.util.Scanner;
import java.util.Arrays;
public class SelectionSortA7{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the weight of 10 People : ");
int[] weight=new int[10];
for(int i=0;i<10;i++){
 weight[i]=sc.nextInt();
}
//selection Sort 
for(int i=0;i<weight.length-1;i++)
{
  int max=i;
  for(int j=i+1;j<weight.length;j++)
  {
     if(weight[max]<weight[j])
     {
      max=j;
     }  
  }
  int temp=weight[i];
  weight[i]=weight[max];
  weight[max]=temp;
}

System.out.println(Arrays.toString(weight));
}
}