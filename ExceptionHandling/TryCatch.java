package ExceptionHandling;

public class TryCatch {
    public static void main(String[] args) {
        try{
            int d=10/0;//infinity  check for d=10/2
            System.out.println("1");
        }
        catch(Exception e)//check for ArithmaeticException and NullPointerException
        {
            System.out.println(e);
            System.out.println("2");
        }
        finally{
            System.out.println("Iam executed");
        }
        System.out.println("3");

        
    }
   
}
