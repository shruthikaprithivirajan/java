public class wrapper {
    public static void main(String[] args){
        String s="456";
        int x=Integer.nextInt(s);
        System.out.println(x);
        int n=100;
        Integer i=Integer.valueOf(n);//boxing
        i=200;//autoboxing
        int a=i.intValue();//unboxing
        int b=i;
    }
    
}
