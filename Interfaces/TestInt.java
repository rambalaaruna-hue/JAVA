package Interfaces;


interface Printable
{
    void print();
}
interface Showable
{
    int a=10;
    void show();
}
public class TestInt  implements Printable,Showable{
      public void print()
    {
        System.out.println("print");
    }
     public void show()
    {
        System.out.println("show");
    }
    public static void main(String[] args) {
        
    TestInt t= new TestInt();
    t.print();
    t.show();
    //t.a=20;
    System.out.println(t.a);
}
}
