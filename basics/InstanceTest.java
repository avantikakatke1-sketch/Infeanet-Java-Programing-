package basics;

class Employee
{
    int id;
    String name;
    double percentage;
}

public class InstanceTest {
    public static void main(String[] args){
        Employee E1=new Employee();
        E1.id=101;
        E1.name="Avantika";
        E1.percentage=90.77;
        System.out.println(E1.id);
        System.out.println(E1.name);
        System.out.println(E1.percentage);

        Employee E2=new Employee();
        E2.id=102;
        E2.name="Anushka";
        System.out.println(E2.id);
        System.out.println(E2.name);
    }
}
