package oops;

public class ThisTest
{
        int number=100; //instance variable

        //this: refers a current class Object
        public void display(int number)
        {
            number=number;
            System.out.println(number);
        }

        public static void main(String[] args) {
            ThisTest thisTest=new ThisTest();
            thisTest.display(999);

        }
    }

