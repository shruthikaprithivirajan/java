class BoxT{
    T value;
    public void set(T v){
        value=v;
    }
    public T get(){
        return value;
    }
}
public class GenericsEx {
    public static void main(String[] args){
        Box<Integer>b=new Box<>();
        b.set(10);
        int i=b.get();
        System.out.println(i);
        
    }
    
}
