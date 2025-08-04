
import java.util.Scanner;
class ZohoPattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the String : ");
        String str=sc.nextLine();
        System.out.println(str.length());
        System.out.println("Number of Split :");
        int n=sc.nextInt();
        int i=0;
        int j=n;
        do{
            if(i==j){
                System.out.print("\n"+str.charAt(i));
                j+=n;
            }
            else{
                System.out.print(str.charAt(i));
            }
            i++;
        }while(i<str.length());
    }
}