package ExceptionHandling;

public class Throw {
    static void check(int a)
    {
        if(a<18)
        {
            throw new ArithmeticException("Not Eligible");
        }
        else
        System.out.println("Eligible");
    }
    public static void main(String[] args) {
        check(12);
    }
}
