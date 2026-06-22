
import java.util.Scanner;
public class Largest{
    public static void main(String[] args){
        Scanner num = new Scanner(System.in);
        System.out.print("Enter a :");
        int a=num. nextInt();
        System .out.print("Enter b:");
        int b=num. nextInt();
        System.out.println("Enter c:");
        int c=num. nextInt();
        if(a>b && a>c)
        {
            System.out.println("a is greater");
        }
        else if (b>a && b>c)
        {
            System.out.println("b is greater");
        }
        else
        {
            System.out.println("c is greater");
        }
        
        }
}