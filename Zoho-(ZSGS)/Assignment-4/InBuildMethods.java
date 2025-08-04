/*6. Design and implement a custom Java class named MyString that mimics the behavior of Java’s built-in String class. 
Your class should store character data internally (e.g., using a char[] or String as input) and should provide the following string methods,
1. int length() – Returns the number of characters.
2. char charAt(int index) – Returns the character at the specified index.
3. boolean equals(MyString other) – Checks if two MyString objects are equal.
4. MyString toUpperCase() – Returns a new string with all characters in uppercase.
5. MyString toLowerCase() – Returns a new string with all characters in lowercase.
6. MyString substring(int start, int end) – Returns a substring from start to end-1.
7. MyString concat(MyString other) – Concatenates another string to the current one.
8. boolean contains(MyString sub) – Checks if a substring exists.
9. int indexOf(char ch) – Returns the index of the first occurrence of the character.
10. MyString replace(char oldChar, char newChar) – Replaces all occurrences of a character.
* Implement proper constructors, including one that takes a char[] or String as input.
* Avoid using any built-in String methods to perform the operations internally.
* Write a main method to demonstrate the working of your MyString class. 
‌*/


import java.util.Scanner;
public class InBuildMethods{
 Scanner sc1=new Scanner(System.in);
     public  final char[] value;
     String str,mystr;
     InBuildMethods(){
         System.out.println("Enter the String : ");
         str=sc1.nextLine();
         this.value=str.toCharArray();
     }
    public static void main(String[] args)
    {    
          
         Scanner sc=new Scanner(System.in);
        System.out.println("Java’s built-in String class\n");
        InBuildMethods in=new InBuildMethods();
        
        System.out.println("1.Find the length() in String : "+in.findLen(in.str)+"\n");
        
        System.out.println("Enter the index value :");
        int index=sc.nextInt();
        sc.nextLine();	
        
        System.out.println("\n2.Find the CharAt() in String : "+in.findcharAt(index));
        System.out.println("Enter the String 2 :");
        String str2=sc.nextLine();
        System.out.println("3.\nFind the Two Strings are equal or not : "+in.findEquals(in.str,str2)+"\n");
        
        System.out.println("4.Find the ToUpperCase() in String : "+in.findToUpperCase(in.str)+"\n");
        
        System.out.println("5.Find the ToLowerCase() in String : "+in.findToLowerCase(in.str)+"\n");
        
        System.out.println("Enter the two index value to find the SubString : ");
        System.out.println("Enter the index 1: ");
        int index1=sc.nextInt();
        System.out.println("Enter the index 1: ");
        int index2=sc.nextInt();
        
        System.out.println("\n6.Find the SubString in a String : "+in.findSubString(index1,index2)+"\n");
        
     
        System.out.println("7.Find the StringConcat in a String : "+in.findStringConcat(str2)+"\n");
        
        System.out.println("8.Find the String contain or not : "+in.findContain(str2)+"\n");
        
        System.out.println("Enter the Character : ");
        char one=sc.next().charAt(0);
        System.out.println("\n9.Find the index() : "+in.findIndex(one)+"\n");
        
        System.out.println("Enter the two Character : ");
        System.out.println("Replace Character : ");
        char replaceChar =sc.next().charAt(0);
        System.out.println("New  Character : ");
        char newChar =sc.next().charAt(0);    
        sc.nextLine();
        
        System.out.println("\n10.Replace the Character: "+in.replace(replaceChar,newChar)+"\n");
        
        
    }
    
    
//1. int length() – Returns the number of characters.
    
    public int findLen(String str){
    int count=0;
    for(char c:value){
       count++;
    }
    return count;  
    }
    
    
//2. char charAt(int index) – Returns the character at the specified index.
    public char findcharAt(int index){
        if (index < 0 || index >= value.length) {
        throw new StringIndexOutOfBoundsException("Index: " + index 
            + ", Length: " + value.length);
          }
    return value[index];
    }
    
    
//3. boolean equals(MyString other) – Checks if two MyString objects are equal.
    
    public boolean findEquals(String str,String str2){
       int res=0;
       for(char ch:value){
       res^=ch;
       }
       for(char ch:str2.toCharArray()){
       res^=ch;
       }
       return res==0;
    }
    
// 4. MyString toUpperCase() – Returns a new string with all characters in uppercase.
   
    public String findToUpperCase(String str){
     StringBuilder s=new StringBuilder();
     char c=' ';
     for(char ch:str.toCharArray())
     {
         if(ch>=97&&ch<=122){
           c=(char)(ch-32);
           s.append(c);
         }
         else{
         s.append(ch);
         }
         
     } 
     return s.toString();
    }
    
    
//5. MyString toLowerCase() – Returns a new string with all characters in lowercase.
    
     public String findToLowerCase(String str){
     StringBuilder st=new StringBuilder();
     char c=' ';
     for(char ch:str.toCharArray())
     {
         if(ch>='A'&&ch<='Z'){
           st.append((char)(ch+32));
         }else{
          st.append(ch);
         }
        
     } 
     return st.toString();
    }
    
    
//6. MyString substring(int start, int end) – Returns a substring from start to end-1.
    
    public String findSubString(int index1,int index2){
    StringBuilder s=new StringBuilder();
     if (index1 < 0 || index2 > value.length || index1 > index2||index2<index1) {
           return "Not valid index";
    }
          for(int i=index1;i<index2;i++){
          s.append(value[i]);
    }
    
    return s.toString();
    }
  
    
//7. MyString concat(MyString other) – Concatenates another string to the current one.
    
    public String findStringConcat(String str2){
        return this.str+str2;   
    }
    
    
    
 //8. boolean contains(MyString sub) – Checks if a substring exists.
    
    public boolean findContain(String str2){
         int n=value.length;
         int m=str2.length();
         if(m==0)return false;
         if(m>n)return false;
         outer : 
         for(int i=0;i<=n-m;i++){
         for(int j=0;j<m;j++){
          if (this.value[i + j] != str2.charAt(j)) {
           continue outer;
          }
         }
         return true;
         }
         return false;
    }
    
    
    
//9. int indexOf(char ch) – Returns the index of the first occurrence of the character.
    
    
    public int findIndex(char c){
     for(int i=0;i<value.length;i++){
     if(this.str.charAt(i)==c){
     return i;
     }
    }
    return -1;
   
}

//10. MyString replace(char oldChar, char newChar) – Replaces all occurrences of a character.
     
     public String replace(char replaceChar,char newChar){
           StringBuilder s=new StringBuilder();
           for(char ch:value){
           if(ch==replaceChar){
           s.append(newChar);
           }
           else{
           s.append(ch);}
           }
           return s.toString();
     }

}



