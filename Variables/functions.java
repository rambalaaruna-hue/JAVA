package Variables;
//Difference between instance variable and static variable
public class functions {
    int I=10;//Instance 
    static int s=20;//static
    public static void main(String[] args) {
        functions f1=new functions();
        functions f2=new functions();
        System.out.println(f1.I);//10
        System.out.println(f2.I);//10
        System.out.println(f1.s);//20
        System.out.println(f2.s);//20
        f1.I=100; f1.s=200;
        System.out.println("-------");
        System.out.println(f1.I);//100
        System.out.println(f2.I);//10
        System.out.println(f1.s);//200
        System.out.println(f2.s);//200
        f1.s=300;//f1.s==f2.s
        System.out.println(f1.s);//300
        System.out.println(f2.s);//300

    }
}
