
import java.util.Scanner;
class Wpattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the N value : ");
        int n=sc.nextInt();
        int i=0;
        int mid=n/2;
        while(i<=mid){
            int j=0;
            while(j<=i){
                System.out.print("W ");
                j++;
            }
            System.out.println();
            i++;
        } 
            int k=mid-1;
            while(k>=0){
                int j1=0;
                while(j1<=k){
                    System.out.print("W ");
                    j1++;
                }
                System.out.println();
                k--;
            }
        }
        
    }
