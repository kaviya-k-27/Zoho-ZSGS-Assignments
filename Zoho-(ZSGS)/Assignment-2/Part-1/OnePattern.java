/*
1    1
 1 1 
  1
 1 1
1    1*/
//pattern a
public class OnePattern{
    public static void main(String str[])
    {
        int n=7;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j==i||j==(n-1)-i){
                    System.out.print("1");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
        
        //pattern b

        System.out.println("\nR pattern : \n");
        int n1=5;
        for(int i=0;i<n1;i++){
            for(int j=0;j<n1;j++){ 
              if(i==0||j==0||i==2||(j==4&&i!=3)||(i==3&&j==3)){
              System.out.print("R");
            }
            else{
             System.out.print(" ");
           }
        }

            System.out.println();
        }

    }
}

