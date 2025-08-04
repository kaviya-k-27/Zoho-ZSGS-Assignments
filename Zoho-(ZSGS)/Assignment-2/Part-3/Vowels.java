/*. Given a string s, reverse only all the vowels in the string and return it.
‌
The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.
‌
Example 1:
Input: s = "hello"
Output: "holle"
‌
Example 2:
Input: s = "leetcode"
Output: "leotcede"
‌
Constraints:
1 <= s.length <= 3 * 10^5
s consist of printable ASCII characters.*/
//import java.util.Arrays;
public class Vowels{
public static void main(String args[]){

System.out.println(toCheck("hello"));
}
public static String toCheck(String str){
     char[] ch=str.toCharArray();
     int l=0,r=ch.length-1;
     while(l<r)
     {
         if((str.charAt(l)!='a'&&str.charAt(l)!='e'&&str.charAt(l)!='i'&&str.charAt(l)!='o'&&str.charAt(l)!='u')){
         l++;
}

     else if(str.charAt(r)!='a'&&str.charAt(r)!='e'&&str.charAt(r)!='i'&&str.charAt(r)!='o'&&str.charAt(r)!='u'){
     r--;
     }
     char temp=ch[l];
     ch[l]=ch[r];
     ch[r]=temp;
     l++;r--;    
     }
     return String.valueOf(ch);
}
}
