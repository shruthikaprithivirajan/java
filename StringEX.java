public class StringEX {
    public static void main(String[] args)
    {
        String s="Hello World java programming"     ;
        System.out.println(s);
        for(char c:s.toCharArray()){
            System.out.println(+" ");
        }
        String[] arr=s.split(" ");
        System.out.println(arr[2]);
        String a=new String("Hello World");
        System.out.println(s.equals(a));
        System.err.println(s==a);
        System.out.println(s.Substring(3,9));
        System.out.println(s.charAt(7));
        System.out.println(s.length());
    }
    
}
