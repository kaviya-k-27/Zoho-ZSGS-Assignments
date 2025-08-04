public class ObjectOrNot{
public static void main(String args[]){
ObjectOrNot a=new ObjectOrNot();

if(a instanceof ObjectOrNot){
System.out.println("This Object is Inside the class");
}
else{
System.out.println("This Object is not Inside the class");
}
}
}
