package Inheritance;
//Multilevel Inheritance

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
class Labradors extends Dog
{
    void printL()
    {
        System.out.println("Lab is in brown color");
    }
}
public class Test2 {
    public static void main(String[] args) {
        Labradors L=new Labradors();
        L.printD();
        L.printA();
        L.printL();
    }
    
}
