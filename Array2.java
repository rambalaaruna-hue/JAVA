import java.util.Scanner;
public class Array2 {
    public static void main(String[] args) {
        int a[]=new int[10];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array less than 10:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("-------");
        for(int i=0;i<n;i++)
        {
            
            System.out.println(a[i]);
        }

    }
}
