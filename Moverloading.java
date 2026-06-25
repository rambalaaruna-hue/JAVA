//Method overloading
class Moverloading{
    static int addition(int a,int b)
    {
        return a+b;
    }
    static int addition(int a,int b,int c)
    {
        return a+b+c;
    }
    static double addition(double a,double b,int c)
    {
        return a+b+c;
    }
    public static void main(String[] args) {
        System.out.println(addition(10,20,30));
        System.out.println(addition(50,100));
        System.out.println(addition(10.6,20.8,30));
    }
}