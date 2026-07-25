abstract class Shapes{
    abstract double calculateArea();
    
}
class Circle extends Shapes{
    int radius;
    Circle(int radius){
        this.radius=radius;
    }
    double calculateArea(){
        return 3.17*radius*radius;
    }
}
public class ShapesEx{
    public static void main(String[] args){
        Circle c=new Circle(5);
        System.out.println("Area ="+c.calculateArea());
    }

}

