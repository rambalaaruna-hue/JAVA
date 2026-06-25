package ThisKeyword;

public class This3 {
    This3()
    {
        System.out.println("Hii");
    }
    This3(int x)
    {
        this();
        System.out.println(x);
    }
    public static void main(String[] args) {
        This3  t =new This3(10);

    }
}
