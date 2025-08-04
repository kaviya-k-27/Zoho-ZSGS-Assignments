import java.util.Arrays;
public class FibonaciiA3{
public static void main(String args[]){
int a=0;
int b=1;
int c;
int[] fib=new int[30];
System.out.println("Fibonacii Series (upto 30 ): ");
for(int i=0;i<30;i++){
fib[i]=a;
c=a+b;
a=b;
b=c;
}
System.out.println(Arrays.toString(fib));
}
}