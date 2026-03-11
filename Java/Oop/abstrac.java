abstract class Shape{
    abstract double area();
    void display(){
        System.out.println("This is a Shape");
    }

}
class Circle extends Shape{
    double radius;
    Circle(double radius){
        this.radius=radius;
    }
    @Override
    double area(){
        return Math.PI*radius*radius;

    }


}
class Rectangle extends Shape{
 double length;
 double breadth;
 Rectangle(double length,double breadth){
     this.length=length;
     this.breadth=breadth;
 }
 @Override
    double area(){
     return length*breadth;
 }
}
class Triangle extends Shape{
 double base;
 double height;

 Triangle(double base,double height){
     this.base=base;
     this.height=height;
 }
 @Override
    double area(){
     return 0.5*base*height;
 }
}


public class abstrac {
    public static void main(String[] args){
        Circle circle=new Circle(5);
        Rectangle rectangle=new Rectangle(5,10);
        Triangle triangle=new Triangle(10,3);
        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}
