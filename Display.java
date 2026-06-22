import java.util.Scanner;
class Display{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        String s=input.nextLine();
        int Age=input.nextInt();
        float Percentage=input.nextFloat();
        System.out.println("Name:"+s);
        System.out.println("Age:"+Age);
        System.out.println("Percentage:"+Percentage);

    }
}
