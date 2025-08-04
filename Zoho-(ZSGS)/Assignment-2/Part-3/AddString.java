/*6. Given two non-negative integers, num1 and num2 represented as string, return the sum of num1 and num2 as a string.
‌
You must solve the problem without using any built-in library for handling large integers (such as BigInteger). You must also not convert the inputs to integers directly.
‌
Example 1:
Input: num1 = "11", num2 = "123"
Output: "134"
‌
Example 2:
Input: num1 = "456", num2 = "77"
Output: "533"
‌
Example 3:
Input: num1 = "0", num2 = "0"
Output: "0"
‌
Constraints:
1 <= num1.length, num2.length <= 10^4
num1 and num2 consist of only digits.
num1 and num2 don't have any leading zeros except for the zero itself.*/





class AddString {
    public static String addStrings(String nums1, String nums2) {
        int i=nums1.length()-1;
        int j=nums2.length()-1;
        int carry=0;
        StringBuilder sc=new StringBuilder();
        while(i>=0||j>=0||carry>0){
            int digit1 =(i>=0)?nums1.charAt(i)-'0':0;
            int digit2 =(j>=0)?nums2.charAt(j)-'0':0;
            int sum=digit1+digit2+carry;
             sc.append(sum%10);
             i--;
             j--;
            carry=sum/10;
        }
    
        return sc.reverse().toString();
        
       
    }
    
    public static void main(String[] args){
        String nums1="11";
        String nums2="123";
        System.out.println(addStrings(nums1,nums2));
    }
}