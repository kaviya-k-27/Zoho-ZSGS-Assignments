
import java.util.Scanner;
class HillPattern {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n value :");
        int num=sc.nextInt();
        int mid =num/2;
        int count=1;
        int i=0;
        while(i<(mid)){
             int space=num-i;
             while(space>0){
                 System.out.print("  ");
                 space--;
             }
             int j=0;
             while(j<=i){
                 System.out.print(count+++"   ");
                 j++;
             }
             System.out.println();
            i++;
        }
        
        int k=(num)-(mid);
         while(k>=0){
            int space=num-k;
             while(space>0){
                 System.out.print("  ");
                 space--;
             }
             int j=0;
             while(j<=k){
                 System.out.print(count+++"   ");
                 j++;
             }
             System.out.println();
            k--; 
         }
    }
}