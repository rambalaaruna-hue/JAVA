package FinalKeyword;
// final class cannot be extended

 final class F{
   void fun()
    {
        System.out.println("Hello");
    }

}
public class Final3 extends F {
    void fun()
    {
         System.out.println("Hii");
    }
    public static void main(String[] args) {
        F f=new Final3();
        f.fun();
    }
}
