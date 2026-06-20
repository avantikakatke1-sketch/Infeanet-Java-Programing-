package oops;

class Shape
{
    double area()
    {
        return 0;
    }
}

class Rectangle extends  Shape{
    int length, breadth;


    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area()
    {
        return length*breadth;
    }
}

class Circle extends Shape{
    int radius;

    public Circle(int radius) {
        this.radius = radius;
    }
    double area()
    {
        return 3.14*radius*radius;
    }
}

class Triangle extends Shape{
    int length, breadth;


    public Triangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    double area()
    {
        return 0.5*length*breadth;
    }
}
public class RTPoly {

    public void printArea(Shape shape)
    {
        System.out.println("area: "+shape.area());
    }

    public static void main(String[] args) {

        RTPoly rtPolyTest=new RTPoly();

        System.out.println("By using upcasting");
        rtPolyTest.printArea(new Rectangle(10,5));
        rtPolyTest.printArea(new Circle(10));
        rtPolyTest.printArea(new Triangle(10,6));

    }
}

