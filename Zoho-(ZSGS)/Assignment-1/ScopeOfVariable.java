 //1.static variable:
      /*static variable shared among  all object of the class
      it is loaded when the class is loaded.  //stored in Method Area;
      not intialize and declared inside the method.
      exits untile the class is unloaded.
      single copy , memory efficient*/
      
//---------------------------------------------------------------
 //2.Local Variable:(store in the stack)
      //inside and accessible the block or methods
      //must be initialized the local variable
 //---------------------------------------------------------------
 
 //3.Instance Variable:(store in the heap)
       //class level varieble;
       //inside the class and outside the method
       
 //---------------------------------------------------------------
 
 //4.final variable
      //code safty
      //constant
 
 
 public class ScopeOfVariable{
 
 static{
 System.out.println("--static block--");
 //System.out.println(a);
 }
 ScopeOfVariable(String gender){
   this.gender=gender;
 }
 static int a=10;
 //static Variable
  static String collegeName="Einstein College of Engineering";
  
  //instance variable
  String nationality="Indian";
  
  //final variable
  final String gender;
  
 public static void main(String args[]){
      System.out.println("--Static Variable--");
      System.out.println("college : "+collegeName);
      //local variable
      System.out.println("--local Variable--");
      int localValue=0;
      System.out.println("Local value : "+localValue);
      
      ScopeOfVariable a=new ScopeOfVariable("male");
      System.out.println("--Instance Variable--");
      System.out.println("Nationality : "+a.nationality);
      System.out.println("--final Variable--");
      System.out.println("gender : "+a.gender);
 }
 }
