
import java.util.Scanner;
public class odd {
    public static void main(String str[]){
        int r=0,c=0;
        for(int i=1;i<=10;i++){
            if(i%2==0){
                r=r+1;
            }
            else{
                c=c+1;
            }
        }
         System.out.println("even:"+r);
        System.out.println("odd:"+c);
    }
}
