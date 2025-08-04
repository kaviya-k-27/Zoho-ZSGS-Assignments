/*5. Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
‌
A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).
‌
Example 1:
Input: s = "abc", t = "ahbgdc"
Output: true
‌
Example 2:
Input: s = "axc", t = "ahbgdc"
Output: false
‌
Constraints:
0 <= s.length <= 100
0 <= t.length <= 10^4
s and t consist only of lowercase English letters.
‌
Follow up: Suppose there are lots of incoming s, say s1, s2, ..., sk where k >= 10^9, and you want to check one by one to see if t has its subsequence. In this scenario, how would you change your code?
‌*/


public class SubString{
public static void main(String args[]){
  String str1="ba"; 
  String str2="abcc";
  System.out.println(tocheck(str1,str2)); 
}
public static boolean tocheck(String str1,String str2)
{ 

     //unorder:
     /* int[] a=new int[26];
      for(int i=0;i<str1.length();i++)
      {
             a[str1.charAt(i)-97]++;
      }
      for(int j=0;j<str2.length();j++)
      {
             a[str2.charAt(j)-97]--;
      }
      for(int j=0;j<str1.length();j++)
      {
             if(a[str1.charAt(j)-97]!=0){
                return false;
            }
      }
      return true;*/

      //order:  
     

     int n=str1.length(),m=str2.length();
     int i=0,j=0;
     while(i<n&&j<m)
     {
      if(str1.charAt(i)==str2.charAt(j))
      {
       i++;
      }
      j++;
     } 
     if(n==i)
     {
      return true;
     }
    return false;
}
}