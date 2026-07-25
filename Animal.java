public class Animal {
    String name;
    void eating(){
        System.out.println("Eating");
    }
    
}
class Cat extends Animal{

}
class InheritanceEx{
    public static void main(String[] args){
        Cat c=new Cat();
        c.eating();

    }
}
