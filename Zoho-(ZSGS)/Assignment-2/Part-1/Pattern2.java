import java.util.Scanner;
//while loop : 
public class Pattern2{
    public static void main(String ars[]){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the n Value : ");
      int n=sc.nextInt();
      int i=0;
      while(i<n){
          int j=0;
         while(j<=i&&i<n-(n/2)){
          System.out.print("W");
          j++;
          System.out.print(j);
         }
        System.out.println();
        int k=n/2;
        while(j>n/2&&){
         
        }
       i++;
      }
    }
}