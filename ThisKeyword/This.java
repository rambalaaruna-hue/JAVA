package ThisKeyword;

public class This {
    String n;
    This (String n)
    {
        this.n=n;//check for this keyword
    }
    void display()
    {
        System.out.println("Tutorial about this keyword "+n);
    }
    public static void main(String[] args) {
        This t=new This("Sun");
        t.display();
    }
}
