public class DoWhileLoop{
public static void main(String args[]){
/*ZOHO
CORP
ORAT
IONS
*/
System.out.println("To print the pattern using DoWhile Loop : ");
System.out.println("Pattern A : ");
String[][] str={
{"ZOHO","Z","O"},
{"CORP","OP"},
{"ORAT"},
{"IONS","KK","IO","TY"}
};

int i=0;
do{
   int j=0;
do{
   System.out.print(str[i][j]+" ");
   j++;
  }while(j<str[i].length);
    System.out.println();
    i++;
 }while(i<str.length);


/*String[] str={"ZOHO","CORP","ORAT","IONS"};
int i=0;
do{
System.out.println(str[i]);
i++;
}while(i<str.length);*/



}
}