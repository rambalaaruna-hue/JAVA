package Constructor;

public class College {
    int a;
    String b;
    College()
    {

    }
    College(int c,String d)
    {
        a=c;
        b=d;
    }
    public static void main(String[] args) {
        College c=new College();
        College c1=new College(45,"Sun");
        College c2=new College(50,"Moon");
        System.out.println(c.a+c.b);
        System.out.println(c1.a+c1.b);
        System.out.println(c2.a+c2.b);

        
    }
}
