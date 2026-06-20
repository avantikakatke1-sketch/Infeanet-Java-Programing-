package oops;

public class ThisTest2 {
        String name = "shivdarshan";

        ThisTest2() {

            System.out.println(" 0 param constructor");
            System.out.println("sadfdsf");
            this("thisssssssssssssss");
        }

        ThisTest2(String param) {
            System.out.println(" 1 param constructor: " + param);
            super();
        }

        public void showName() {
            String name = "shreyash";
            System.out.println(name);
            System.out.println(this.name);
        }

        public void testMethod() {
            System.out.println("i am from test method");
            this.showName(); //call another instance method
        }

        public static void main(String[] args) {
            ThisTest2 thisTest2 = new ThisTest2();
            thisTest2.testMethod();
        }
    }

