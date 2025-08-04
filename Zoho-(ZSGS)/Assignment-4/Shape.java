/*5. Create a class named Shape with a method that prints "This is a shape". 
Create another class named Polygon inheriting the Shape class with the same method that prints "Polygon is a shape".
Create two other classes named Rectangle and Triangle having the same method which prints "Rectangle is a polygon" and "Triangle is a polygon" respectively.
Again, make another class named Square having the same method which prints "Square is a rectangle".
Now, try calling the method by the object of each of these classes.*/


public class Shape{
    public static void main(String[] args)
    {
     Square s=new Square();
     s.print();
     Triangle t=new Triangle();
     t.print();
     Rectangle r=new Rectangle();
     r.print();
     Polygon p=new Polygon();
     p.print();
     Shape sh=new Shape();
     sh.print();   
    }
    void print()
    {
    System.out.println("This is Shape");
    }
}

class Polygon extends Shape{
    void print()
    {
    System.out.println("This is Polygon Shape ");
    }
}

class Rectangle extends Polygon{
  void print()
    {
    System.out.println("This is Rectangle Polygon ");
    }
}
class Triangle extends  Polygon{
  void print()
    {
    System.out.println("This is Triangle Polygon");
    }
}
class Square extends Rectangle{
   void print()
    {
    System.out.println("Square is a Rectangle");
    }
}