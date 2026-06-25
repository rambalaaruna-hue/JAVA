
import java.util.Scanner;
public class functions {
    static int printAdd(int x,int y)
    {
        System.out.println("The sum is:" +(x+y));
        return x+y;
    }
    public static void main(String[] args) {
        System.out.println("Enter 2 numbers");
        Scanner sc=new Scanner(System.in);
        //System.out.println("Enter a:");
        int a=sc.nextInt();
        //System.out.println("Enter b:");
        int b=sc.nextInt();
        printAdd(a,b);
    }
}
    

