package Inheritance;
//Single Inheritance

class Animal
{
    void printA()
    {
        System.out.println("Animal is running");
    }
}
class Dog extends Animal
{
    void printD()
    {
        System.out.println("Dog is barking");
    }
}
public class Test {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.printD();
        d.printA();
    }
    
}
