package FinalKeyword;
//Declare variable as final then it cannot be changes.It will be constant


public class Final {
    final  int a=10;
    public static void main(String[] args) {
       Final f=new Final();
        f.a=20;
        System.out.println(f.a);
    }
}
