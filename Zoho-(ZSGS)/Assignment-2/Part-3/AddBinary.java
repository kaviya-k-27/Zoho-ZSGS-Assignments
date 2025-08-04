/*1. Given two binary strings a and b, return their sum as a binary string.
 Input: a = "11", b = "1"
 Output: "100"
‌
 Input: a = "1010", b = "1011"
 Output: "10101"
‌
 Constraints:
 1 <= a.length, b.length <= 10^4
 a and b consist only of '0' or '1' characters.
 Each string does not contain leading zeros except for the zero itself.*/
import java.util.Scanner;
public class AddBinary{
    public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the Binary String1 (Ex.0101):  ");
         String a=sc.next();
         System.out.println("Enter the Binary String2 (Ex.0101):  ");
         String b=sc.next();
         System.out.println("Add Two Binary : "+checked(a,b) );

    }
    public static String checked(String a, String b){
        int len1=a.length()-1, 
        len2=b.length()-1,
        carry =0;
        StringBuilder str=new StringBuilder();
        while(len1>=0||len2>=0||carry==1)
        {
         int add1=len1>=0?a.charAt(len1--)-'0':0;
         int add2=len2>=0?b.charAt(len2--)-'0':0;
         int total=add1+add2+carry;
        str.append(total%2);
        carry= total/2;
        }
    return str.reverse().toString();
    }
}