import java.util.Scanner;
public class WhileEx {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
       /*  int count=0;
        while (n>0){
            n/=10;
            count++;
        }
        System.out.println(count);*/
        int sum=0;
        while(n>0)
            int digit=n%10;
            sum+=digit;
            n/=10;
    }
    
}
