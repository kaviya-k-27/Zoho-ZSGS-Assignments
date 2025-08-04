import java.util.Scanner;
class YearOfGraduationA6{
public static void main(String arg[]){
int [] years={1982, 1987, 1993, 1996, 1999, 2003, 2006, 2007, 2009, 2010, 2016, 2022};
int left=0,right=years.length-1;
Scanner sc=new Scanner(System.in);
System.out.println("Enter your Year of Graduation :");
int input=sc.nextInt();
boolean fact=true;
while(left<right)
{
    int mid=left+(right-left)/2;
    if(years[mid]==input)
    {
     fact=false;
     System.out.println("record exists");
    break;
    }
    else if(input<years[mid])
   {
    left=mid+1;
   }
   else{
   right=mid-1;
   }
}
if(fact){
     System.out.println("record does not exits");
}
}
}