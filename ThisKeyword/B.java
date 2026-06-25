package ThisKeyword;

public class B {
    B getB()
    {
        return this;
    }
    void dis()
    {
        System.out.println("Hello");
    }
      public static void main(String[] args) {
        new B().getB().dis();
    }
}
