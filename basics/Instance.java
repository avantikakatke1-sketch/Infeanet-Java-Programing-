package basics;

class Student
{
   int rollNo;  //instance variable
}
public class Instance {

    public static void main(String[] args) {
        Student S1=new Student();
        S1.rollNo=75;
        System.out.println(S1.rollNo);
    }
}
