package oops;


class Super
{
    int number=111;
    public void demo()
    {
        System.out.println("super class demo method");
    }
}

class Sub extends  Super
{
    int number=999;

    public void showInfo()
    {
        System.out.println(number);
        System.out.println(super.number);


    }

    public void demo()
    {
        super.demo();
        System.out.println("child class demo method");
    }
}

public class SuperClass {
    public static void main(String[] args) {
        Sub childObject=new Sub();
        childObject.showInfo();
        childObject.demo();

    }
}

