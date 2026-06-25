package ThisKeyword;

class C{
    This5 ob;
    C(This5 ob)
    {
        this.ob=ob;
    }
    void display()
    {
        System.out.println(ob.data);
    }
}

public class This5 {
    int data=100;
    This5()
    {
        C c=new C(this);
        c.display();
    }
    public static void main(String[] args) {
        This5 t=new This5();
    }

}
