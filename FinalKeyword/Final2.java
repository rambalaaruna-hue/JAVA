package FinalKeyword;
//final Method cannot be ovverided

class F{
   final void fun()
    {
        System.out.println("Hello");
    }

}
public class Final2 extends F {
    void fun()
    {
         System.out.println("Hii");
    }
public static void main(String[] args) {
    F f=new Final2();
    f.fun();
}
}
