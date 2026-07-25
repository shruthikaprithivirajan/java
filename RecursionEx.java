public class RecursionEx {
    Static void print()
    {
        print();
        System.out.println("Hello");
        print(n-1);
    }
    public static void main()   
    
}
static int fact(int n)
{
    if(n==1) return 1;
    return n*fact(n-1);
}
public static void main(String[] args)
{
    System.out.println(fact(5));
}
}
