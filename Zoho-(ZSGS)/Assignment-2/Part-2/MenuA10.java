import java.util.Scanner;
public class MenuA10{
static int sum=0;
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=0;
System.out.println("Enter the No of row(m1):");
int m1=sc.nextInt();
System.out.println("Enter the No of Column(m2):");
int m2=sc.nextInt();
int[][] matrix=new int[m1][m2];
int[] row=new int[m1];
 int[] col=new int[m2];
do{
System.out.println();
System.out.println("Select your option(Menu) :  ");
System.out.println("1. To input elements into matrix");
System.out.println("2. To display elements of matrix");
System.out.println("3. Sum of all elements of matrix");
System.out.println("4. To display row-wise sum of matrix");
System.out.println("5. To display column-wise sum of matrix");
System.out.println("6. To create transpose of matrix");
System.out.println("7. Cancel (Exit) ");
System.out.println("------------------------------");
System.out.print("Enter Your Option :   ");

n=sc.nextInt();
switch(n){
case 1:
    ToGet(matrix,m1,m2,sc,row);
    break;
case 2:
    ToDisplay(matrix,m1,m2);
    break;
case 3:
    ToSum();
    break;
case 4:
     ToSumOfRow(row);
     break;
case 5:
    ToSumOfColumn(matrix,m1,m2,col);
    break;
case 6:
     ToTranspose(matrix,m1,m2);    
     break;
case 7:
     break;
default:
    System.out.println("Enter the Valid option ...");
}
}while(n!=7);
}

public static void ToGet(int[][] matrix,int m1,int m2,Scanner sc,int[] row){

System.out.println("Enter the 2D Array Elements "+(m1*m2)+" : ");
for(int i=0;i<m1;i++)
{
 int temp=0;
 for(int j=0;j<m2;j++)
  {
   matrix[i][j]=sc.nextInt();
   sum+=matrix[i][j];
   temp+=matrix[i][j];
  }
  row[i]=temp;
}
return;
}


public static void ToDisplay(int[][] matrix,int m1,int m2){
System.out.println(" Display the 2D Array : ");
//Scanner sc=new Scanner(System.in);
for(int i=0;i<m1;i++)
{
 for(int j=0;j<m2;j++)
  {
   System.out.print(matrix[i][j]+" ");
  }
  System.out.println();
}
return;
}

public static void ToSum(){
System.out.println("The Sum of All the elements : "+sum);
return;
}

public static void ToSumOfRow(int[] row){

for(int i=0;i<row.length;i++)
{ 
 System.out.println(row[i]+"  ");
}
return;
}


public static void ToSumOfColumn(int[][] matrix,int m1,int m2,int[] col)
{

 for(int i=0;i<m2;i++)
 {
   int temp=0;
   for(int j=0;j<m1;j++)
   {
    temp+=matrix[j][i]; 
   }
   col[i]=temp;
   System.out.println(col[i]);
 }

return;
}


public static void ToTranspose(int[][] matrix,int m1,int m2){

System.out.println("The Transpose Matrix : ");
for(int i=0;i<m2;i++)
{

 for(int j=0;j<m1;j++)
  {
   System.out.print(matrix[j][i]+" " );
  }
  System.out.println();
}
return;
}

}