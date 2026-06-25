package Inheritance;
//Heirarchical Inheritance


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
class Cat extends Animal
{
    void printC()
    {
        System.out.println("Cat says meow");
    }
}
public class Test3 {
    public static void main(String[] args) {
        Dog d=new Dog();
        Cat c=new Cat();
        d.printA();
        d.printD();
        c.printA();
        c.printC();
    }
}
