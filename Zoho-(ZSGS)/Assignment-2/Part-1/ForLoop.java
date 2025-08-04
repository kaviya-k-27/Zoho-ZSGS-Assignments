import java.util.Scanner;
public class ForLoop{
public static void main(String args[]){
System.out.println("Print the Pattern Using for loop");


System.out.println("Pattern A : ");
int[][] input={
{1,1},
{1,1},
{1},
{1,1},
{1,1}
};
for(int i=0;i<input.length;i++){
   for(int j=0;j<input[i].length;j++){
        System.out.print(input[i][j]);
}
System.out.println();
}


System.out.println("Pattern B : ");
char [][] input2={
{'R','R','R','R'},
{'R','R'},
{'R','R','R','R'},
{'R','R'},
{'R','R'}
};
for(int i=0;i<input2.length;i++){
   for(int j=0;j<input2[i].length;j++){
        System.out.print(input2[i][j]);
}
System.out.println();
}



//Scanner sc=new Scanner(System.in);
//System.out.println("Enter the N value : ");
//int n=sc.nextInt();
//System.out.println();
//int mid=n/2;
//for(int i=0;i<n;i++){
//if(mid==i){
//System.out.println("1");
//}
//else{
//System.out.println("1"+" "+"1");
//}
//}
}
}
