package Methods;
//Call by Reference
public class Ref {
   int a;
   int b;
    private static void add(Ref op,Ref op1)
    {
        op.a=10;
        System.out.println("Result from method:"+(op.a+op.b));
    }
    public static void main(String[] args) {
        Ref op=new Ref();
        Ref op1=new Ref();
        op.a=2; op.b=3;
        System.out.println("Before passing:"+(op.a+op.b));
        add(op,op);
        System.out.println("After calling:"+(op.a+op.b));
    }
}
