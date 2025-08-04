public class OrderOfBlock{
//static block
static{
System.out.println("i'm Static Block 1");
System.out.println("when the class is loaded,static block is start loaded.");
System.out.println("------------");
}
//Intializer Block or instance block
{
System.out.println("I'm intializer Block or instance block 2 ");
System.out.println("when the object is created instance block is loaded and then the constructor called");
System.out.println("------------");
}

//constructor block
OrderOfBlock(){
System.out.println("i'm constructor");
System.out.println("When the object is created instance block is created after constructor is loaded");
System.out.println("------------");
}
public static void main(String args[]){
  //create the object
  OrderOfBlock a=new OrderOfBlock();
}
}
