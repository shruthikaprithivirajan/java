abstract class Animal{//Abstract.class
    abstract void sound();//A.method
    void sleep(){//concrete method
        System.out.println("Sleeping");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class AbstractionEx{
    public static void main(String[] args){
        Dog d=new Dog();
        d.sleep();
    }
}
