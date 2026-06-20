package oops;

public class Constructor {
    Constructor()
    {
        System.out.println("i am constructor - 0 param");
    }
    Constructor(int param1)
    {
        System.out.println("i am constructor - 1 param: "+param1);
    }
    Constructor(int param1, String param2)
    {
        System.out.println("i am constructor - 2 param: ");
    }
    Constructor(String p1, int p2)
    {
        System.out.println("i am constructor - 2 param in diff order: ");
    }
    public static void main(String[] args) {
        new Constructor(100);
        new Constructor();
        new Constructor(10,"20");
        new Constructor("10",20);

    }
}

