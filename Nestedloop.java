import java.util.Scanner;
public class Nestedloop {
    public static void main(String[] args){
       /*  for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++)
            System.out.println(i);
        }
       System.out.print(j+" ");
        }
        System.out.println();*/
        Scanner num= new Scanner(System.in);
        int n=num.nextInt();
        /*for(int i=1;i<=5;i++){
             for(int j=1;j<=n;j++)
           for(int j=1;j<=i;j++)
           for(int j=1;j<=i;j++)*/
           for(int i=5;i>=1;i--)
            {
                for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
            
        }
    }
    

}