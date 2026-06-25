import java.util.Scanner;
public class Lo {
    public static void main(String str[]){
        Scanner ss=new Scanner(System.in);
        System.out.println("enter the no:");
        int n=ss.nextInt();
        for(int i=n;i>=1;i--){
            for(int s=0;s<n;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
