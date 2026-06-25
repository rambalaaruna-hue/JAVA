package ThisKeyword;

public class This4 {
    void m(This4 obj)
    {
        System.out.println("Invoked");
    }
    void s()
    {
        m(this);
    }
    public static void main(String[] args) {
        This4 t=new This4();
        t.s();
    }
}
