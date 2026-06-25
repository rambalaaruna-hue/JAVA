class Outer
{
    void print()
    {
        System.out.println("Iam Outer");
    }
}

public class NonNested {
    void printName()
    {
        System.out.println("Iam Non Nested");
    }
    public static void main(String[] args) {
        NonNested n= new NonNested();
        Outer o=new Outer();
        n.printName();
        o.print();
    }
}
