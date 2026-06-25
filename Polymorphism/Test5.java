package Polymorphism;
//Method hiding and Method overriding

class Animal
{
    static void run1()
    {
        System.out.println("h--Animal is running");
    }
    void run2()
    {
        System.out.println("o--Animal is running");
    }
}
class Cheetah extends Animal
{
    static void run1()
    {
        System.out.println("h--Cheetah runs fastly");
    }
    void run2()
    {
        System.out.println("o--Cheetah runs fastly");
    }
}

public class Test5 {
    public static void main(String[] args) {
        //Animal a=new Animal();
        //Cheetah a=new Cheetah();
        Animal a=new Cheetah();
        a.run1();
        a.run2();
    }
}
