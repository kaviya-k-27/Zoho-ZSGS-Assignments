public class WhileLoop{
public static void main(String[] args){
System.out.println("Print the Pattern using while Loop : ");
int[][] pattern1={
{1},
{2,3},
{4,5,6},
{7,8},
{9}
};

System.out.println("Pattern A : ");
int i=0;
while(i<pattern1.length){
int j=0;
while(j<pattern1[i].length){
System.out.print(pattern1[i][j]+" ");
j++;
}
System.out.println();
i++;
}


System.out.println();
System.out.println("Pattern B : ");
char[][] pattern={
{'W'},
{'W','W'},
{'W','W','W'},
{'W','W'},
{'W'}
};

int i1=0;
while(i1<pattern.length){
int j=0;
while(j<pattern[i1].length){
System.out.print(pattern[i1][j]+" ");
j++;
}
System.out.println();
i1++;
}





/* int i=1;
        int n=5;
        int num=1;
        int[] rowcount= {1, 2, 3, 2, 1}; 
        while(i<=n){
            int j=1;
            while(j<=rowcount[i-1]&&num<=9){
                System.out.print(num+" ");
                num++;
                j++;
            }
            System.out.println();
            i++;
        }
    }*/
}
}