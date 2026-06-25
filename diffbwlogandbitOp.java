public class diffbwlogandbitOp {
    public static void main(String[] args) {
        int a=10,b=5,c=3;
        System.out.println(a<b && a++ >b);//logical op do not checks 2nd condition if 1st condition is false
        System.out.println(a);
        System.out.println(a<b & a++ >b);//bitwise op will checks 2nd condition even 1st condition is false
        System.out.println(a);

        int d=20,e=15,f=5;
        System.out.println(d>e || d++ <e);
        System.out.println(d);
        System.out.println(d>e | d++ <e);
        System.out.println(d);
    }
}

