package basics;

public class Operator {
    public static void main(String[] args)
    {
        int a=10,b=5;
        //Arithmetic operators
        System.out.println("Adition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("Multiplication:"+(a*b));
        System.out.println("Division:"+(a/b));
        System.out.println("Modulus:"+(a % b));

        //Relational operator
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a==b);
        System.out.println(a!=b);

        //Logical operator
        System.out.println(a>b && b>0);
        System.out.println(a>b || b<0);
        System.out.println(!(a>b));

        //Assignment operator
        int x=10;
        x+=5;
        System.out.println("x="+x);


    }
}
