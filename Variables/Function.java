package Variables;
//Local variables
public class Function {
    void printName()
    {
    String a="Rosy";
    System.out.println("My name is "+a);
    }//End of function ==deallocates memory
    public static void main(String[] args) {
        Function obj=new Function();
        obj.printName();//method calling==memory allocates
    }
}
