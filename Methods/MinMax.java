package Methods;
//Difference between instance and static methods
import java.util.Scanner;
public class MinMax {
     void min(int a,int b)//Parameters Formal parameters
    {
        if(a>b)
        System.out.println(+a+" is max");
        else
        System.out.println(+b+" is max");
        

    }
    public static void main(String[] args) {
        MinMax m1=new MinMax();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 no");
        int c=sc.nextInt();
        int d=sc.nextInt();
        m1.min(c,d);//Arguments Actual parameters
    }
}
