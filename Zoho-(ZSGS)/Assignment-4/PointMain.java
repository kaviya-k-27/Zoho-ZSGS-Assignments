/*3. A class Point is declared as follows:
class Point{
public:
Point(){int=0;int=0;} //default constructor
void setPoint(int,int); //set coordinates
int getX() const {return x;} //get x coordinates
int getY() const {return y;} //get y coordinates
void printPoint(); // print (x,y) coordinates
private int x;
private int y;
};
Write the implementation of the class Point in the same file.
Then, declare a class called Circle that is derived from the class Point. 
The class Circle has public member functions Circle (constructor), setRadius(), getRadius() and area() and one private data member radius.
The class Circle indirectly uses private member x and y of class Point to store the coordinate of the center of the circle. 
The class Circle also checks to make sure the radius value is a positive number, otherwise it is set to default value 1.
Note: The private members of class Point can only be indirectly accessed by class Circle using public methods of class point.
Implement the class Circle and write a driver program to test the class Circle. An example of the output of the driver program is.
Enter x: 2
Enter y: 2
Enter radius: 1
Circle center is (2,2)
Radius is 1
Area is 3.14 */

import java.util.Scanner;
class Point{
   private int x;
   private int y;
   public Point(){
     x=0;
     y=0;
     //default constructor
   }

   void setPoint(int x,int y){
    //set coordinates
    this.x=x;
    this.y=y;
    
   }
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    void printPoint(){
    // print (x,y) coordinates
    System.out.println("Circle Center is  ("+x+","+y+")");
    }

}
class Circle extends Point{
      private int radius; 
      public Circle()
      {
      radius=1;
      }
      void setRadius(int r)
      {
        if(r<0)
        {
         radius=1;
        }
      }
      int  getRadius()
      {
         return radius;
      }  
      double area(Circle obj){
       return 3.14*obj.radius*obj.radius;
      }


}

public class PointMain{
  public static void main(String[] args)
  {
    Circle A=new Circle();  
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the X Value : ");
    int x=sc.nextInt();
    System.out.println("Enter the Y Value : ");
    int y=sc.nextInt();
    A.setPoint(x,y);
    System.out.println("Enter the radius  Value : ");
    int radius=sc.nextInt();
    A.setRadius(radius);
    A.printPoint();
   System.out.println("The Radius  is : "+ A.getRadius());
   System.out.println("The Area is "+ A.area(A));
  }
}




