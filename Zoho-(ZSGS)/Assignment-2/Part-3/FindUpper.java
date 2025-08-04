/*8. We define the usage of capitals in a word to be right when one of the following cases holds:
1. All letters in this word are capitals, like "USA".
2. All letters in this word are not capitals, like "leetcode".
3. Only the first letter in this word is capital, like "Google".
Given a string word, return true if the usage of capitals in it is right.
Example 1:
Input: word = "USA"
Output: true
‌
Example 2:
Input: word = "FlaG"
Output: false
‌
Constraints:
1 <= word.length <= 100
word consists of lowercase and uppercase English letters.*/


public class FindUpper{
public static void main(String[] args){ 
String word="Hello";
              int count =0;
              for(char c:word.toCharArray()){
                if(Character.isUpperCase(c)){
                    count++;
                }
              }
              if(Character.isUpperCase(word.charAt(0))){
                if(count==1){
                    System.out.println("true");
                     return;
                }
                else if(count==word.length()){
                    System.out.println("true");
                    return;
              }
              }
               else if(count==0){
                    System.out.println("true");
                    return;
              }
              System.out.println("false");
}
}