package oops;

class Parent
{
    boolean isHouse;

    public void totalNetWorth()
    {
        System.out.println(" 50 lakh rupees!!" );
    }

    public void marriage()
    {
        System.out.println("You have to get marry with girl whose name is PushpaLataDevi ");
    }

}

class Child extends Parent
{
    public void marriage()
    {
        System.out.println("not ready to get married ");
    }
    public void playCricket()
    {
        System.out.println("Child is playing cricket ...");
    }
}

public class ORT {
    public static void main(String[] args) {


        Parent parent=new Child();
        parent.marriage();
        parent.totalNetWorth();


    }
}

