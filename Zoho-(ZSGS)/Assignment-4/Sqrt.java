/*2. Construct a base class called twoD contains x and y and methods to read and write the x and y. 
Create another class called threeD which is derived from twoD and also contains z and write methods to read and write z. 
Also write a method to find the distance of two threeD Points.
sqrt((x2-x1)^2+(y2-y1)^2+(z2-z1)^2)
In main:
Create one ThreeD object using the default constructor.
Use the setters to set x, y, and z.
Create the second ThreeD object using the constructor with three arguments.
in the TwoD class:
Add a cout statement to the TwoD default constructor with a message "TwoD default constructor"
Add a cout statement to other TwoD constructor with a message "TwoD constructor with two arguments"*/

public class Sqrt
{
   public static void main(String[] args)
   {
    threeD three=new threeD();
        three.setX(0);
        three.setY(0);
        three.setZ(0);
    threeD three2=new threeD(6,5,4);
    three.display(three,three2);
   }
}


class twoD 
{ 
  int x,y;
  twoD()
  {
   System.out.println("TwoD Default Constructor is called");
  }
  twoD(int x,int y)
  {
   this.x=x;
   this.y=y;
   System.out.println("TwoD  Constructor with two arguments is called");
  }
  void setX(int x){
   this.x=x;
  }
  void setY(int y){
   this.y=y;
  }
  
}
 class threeD extends twoD
{
   int z;
   threeD(){
    
   }
   threeD(int x,int y,int z)
   {
   super(x,y);
   this.z=z;
   }
   void setZ(int z){
   this.z=z;
  }
   void display(threeD thD,threeD seD)
   {
     int res1=thD.x-seD.x;
     int res2=thD.y-seD.y;
     int res3=thD.z-seD.z;
     double result=Math.sqrt((res1*res1)+(res2*res2)+(res3*res3));
     System.out.println("find the distance of two threeD Points :   "+result);
   }

}