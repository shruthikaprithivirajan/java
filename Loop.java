import java.util.Scanner;
class Loop{
public static void main(String str[]){
    Scanner ss=new Scanner(System.in);
    int n=ss.nextInt();
    for(int i=0;i<n;i++){
        for(int s=0;s<n-i;s++){
            System.out.print(" ");
        }
        for(int j=0-i;j<i+1;j++){
            System.out.print("*");
        }
     System.out.println();
    }
}
}