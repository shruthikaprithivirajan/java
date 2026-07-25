import java.util.Scanner;
public class PalindromeEx {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();
        int n=s.length();
        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!=s.charAt(n-1-i)){
                System.out.println("Not Palindrome");
                return;
            }
            
        }
        System.out.println("Palindrome");
    }
    
}
