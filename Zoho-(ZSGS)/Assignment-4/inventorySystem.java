/*6. Design a simple inventory system in Java using object-oriented principles that demonstrates the use of static variables and object containment.
Create two classes:
---Store
---Product
‌
Requirements:
The Store class should have:
a. storeName and storeLocation as static variables since they are common to all products in the store.
b. A static method setStoreDetails(String name, String location) to initialize the static variables.
c. A static method displayStoreDetails() to print store details.
d. A list to maintain multiple Product objects (i.e., the store contains many products).
e. A method addProduct(Product product) to add products to the store.
f. A method displayAllProducts() to display details of all products.
‌
The Product class should have:
a. Product ID, name, price, and quantity as instance variables.
b. A constructor to initialize these fields.
c. A method displayProduct() to show product details.
‌
Task:
Implement the above classes and demonstrate their use in the main() method by:
a. Setting store details once.
b. Creating multiple product objects.
c. Adding them to the store.
d. Displaying store and product information.
‌
Also Check how many .class files are generated.*/
import java.util.List;
import java.util.ArrayList;
public class inventorySystem{
public static void main(String args[])
{
  Store s=new Store();
  s.setStoreDetails("ZohoBook Store","Tenkasi");
 // s.displayStoreDetails();
  Product p1=new Product(101,"Book",1000,2);
  Product p2=new Product(102,"NoteBook",1000,4);
  Product p3=new Product(103,"pen",100,20);
  s.addProduct(p1);
  s.addProduct(p2);
  s.addProduct(p3);
  s.displayStoreDetails();
  s.displayAllProducts();
  
}}

class Store{
//a.intialize the static variable
public static String storeName;
public static String location;
 List<Product> products=new ArrayList<>();
 //int val=10;

public static void setStoreDetails(String storeName,String location)
{
    Store.storeName=storeName;
    Store.location=location;
}
public static void displayStoreDetails()
{
System.out.println("STORE NAME : "+storeName+"\nLOCATION : "+location);
}

public  void addProduct(Product obj)
{
      // Store add=new Store();
        products.add(obj);
        //System.out.println("product Added Successfully ...");
}
public  void displayAllProducts()
{
    for(Product P1:products){
        System.out.println("-----------------------");
        P1.display();
    }
}
}


class Product{
 int productId;
 String productName;
 int price;
 int quantity;
 public Product(int id,String pname,int rs,int quan)
 {
 productId=id;
 productName=pname;
 price=rs;
 quantity=quan;
 }
 public  void display()
 {
    System.out.println("ProductId : "+productId+"\nProductName :"
      +productName+"\nPrice :"+price+"\nQuantity : "+quantity);
 }
}
