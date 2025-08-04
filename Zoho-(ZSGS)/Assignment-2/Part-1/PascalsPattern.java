
import java.util.Scanner;
class PascalsPattern{
    public static void main(String[] args) {
        System.out.println("Pascals Pattern");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the row :");
        int n=sc.nextInt();
       
        int i=0;
        do{ int j=0;
            int space=n-i;
            do{
            System.out.print(" ");
            j++;
            }while(j<space);
            
            int k=0;
           int number =1;
            do{
                System.out.print(number+"  ");
                number=number*(i-k)/(k+1);
                k++;
            }while(k<=i);
            i++;
            space--;
            System.out.println();
        }while(i<n);
    }
}