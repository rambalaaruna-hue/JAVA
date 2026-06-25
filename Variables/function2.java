package Variables;
//instance variable and static variable
public class function2 {
    int I=10;
    public String str;
    static int s=20;
      void printValue()
    {
        System.out.println(I);
    }
    public static void main(String[] args) {
        function2 f1=new function2();
        System.out.println(f1.I);
        System.out.println(f1.str);//String default value is null
        System.out.println(s);
        f1.printValue();
        System.out.println(function2.s);
        System.out.println(f1.s);
    }

}
