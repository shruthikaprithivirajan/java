import java.util.Scanner;
public class Character {
    public static void main (String[] args)
{
    Scanner letter = new Scanner(System.in);
    System.out.println("Enter a character");
    char a = letter.next().charAt(0);
    int b = a;
    if (b>=65 && b<=90)
    {
        System.out.println("The character is  in upper case");

    }
    else if(b>=97 && b<=122)
    {
        System.out.println("The character is in lower case");
    }
    else if(b>=48 && b<=57)
    {
        System.out.println("The character is number");
    }
    else
    {
        System.out.println("The character is in Special case");
    }
    
}


    
}
