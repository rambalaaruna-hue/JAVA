package Absraction;

abstract class Parts
{
    String n;
    Parts(String n)
    {
        this.n=n;
    }
    abstract void function();
    void f()
    {
        System.out.println(n);
    }
}
class Brakes extends Parts{
    String n;
    Brakes(String n)
    {
        super(n);

    }
    void function()
    {
        System.out.println("Car should be halted");
    }
}
class Accelerator extends Parts{
    String n;
    Accelerator(String n)
    {
        super(n);

    }
    void function()
    {
        System.out.println("Car is accelerated");
    }
}
class Gear extends Parts{
    String n;
    int ge;
    Gear(String n,int ge)
    {
        super(n);
        this.ge=ge;
    }
    void function()
    {
        System.out.println("Car gear should be changed " +ge);
    }
}

public class Car {
    public static void main(String[] args) {
        Brakes b=new Brakes("Brakes");
        b.function(); b.f();
        Accelerator a=new Accelerator("Accelerator");
        a.function(); a.f();
        Gear g=new Gear("Gear",5);
        g.function(); g.f();

    }
}
