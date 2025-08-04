package Stringutils;
public class StringMethod{
    //concat
    public String concat(String str1,String str2){
    return str1 + str2;
    }
    
    //findLen
    public int findLen(String str){
    int count=0;
    for(char c:str.toCharArray()){
    count++;
    }
    return count;
    }
    
    //Reverse String
    public String stringReverse(String str){
      StringBuilder res=new StringBuilder();
      for(int i=str.length()-1;i>=0;i--){
          res.append(str.charAt(i));
      }
      return res.toString();
    }
}
