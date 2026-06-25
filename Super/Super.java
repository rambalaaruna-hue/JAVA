package Super;
//parent class instance variable and method using super keyword

class Device
{
    String n="lg";
    void display()
    {
        System.out.println("Iam an electronic device.");
    }
}
class Tv extends Device
{
    String n="sony";
    void display()
    {
        System.out.println((n));
        System.out.println(super.n);
        System.out.println("Iam a Tv.");
        super.display();
    }
}

public class Super {
    public static void main(String[] args) {
        Tv t=new Tv();
        t.display();
    }
}
