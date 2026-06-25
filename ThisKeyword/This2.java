package ThisKeyword;

public class This2 {
    void display()
    {
        this.display1();
        System.out.println("Tutorial about this keyword ");
    }
    void display1()
    {
        System.out.println("Hii");
    }
    public static void main(String[] args) {
        This2 t=new This2();
        t.display();
    }
}
