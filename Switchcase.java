import java.util.Scanner;
class Switchcase{

    public static void main(String[] args){
       Scanner input = new Scanner(System.in);
       System.out.println("Enter a Number");
       int a = input.nextInt();
       System.out.println("Enter a number");
       int b = input.nextInt();
       char c=input.next().charAt(0);

        switch(c){
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break; 
            case '*':
                System.out.println(a*b);
                break;
            case '/':
                System.out.println(a/b);
                break;              
        
        }
    }
}


