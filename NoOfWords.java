import java.util.Scanner;
public class NoOfWords{
    public static void main(String[] args){
        String s="Hello from java programing";
        String[] arr=s.split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            sb.append(arr[i]);
        }
        /*int WordCount=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==32){
                WordCount++;
            }
        }
        System.out.println(WordCount+1);*/
        System.out.println(sb.toString());
    }
}
