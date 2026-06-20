package oops;

public class Encapsulation {

    private int age;
    private String name;

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name=name;
    }
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age<18||age>100)
            System.out.println("please enter valid age . valid age range: 18 to 100");
        else
            this.age = age;
    }

    public boolean canVote(int age)
    {
        return age>=18;

    }
public static void main(String[] args)
    {
        Encapsulation e=new Encapsulation();

        e.setName("Avantika");
        e.setAge(20);

        System.out.println(e.getName());
        System.out.println(e.getAge());
        System.out.println(e.canVote(e.getAge()));
    }
}

