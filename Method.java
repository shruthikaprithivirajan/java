public class Method {
    public int  addNumbers(int num1,int num2)
    {
        return num1+num2;
    }
    public static int subNumbers(int num1,int num2){
        return num1-num2;
    }
    public static void one(){
        two();
        System.out.println("From method one");
    }
    public static void two(){
        three();
        System.out.println("From method two");
    }
    public static void three(){
        System.out.println("From method three");
    }
    public static void main(String[] args){
        one();
        Method obj=new Method();
        System.out.println(obj.addNumbers(11,22));
        System.out.println(obj.subNumbers(11,22));
    }
    
}
