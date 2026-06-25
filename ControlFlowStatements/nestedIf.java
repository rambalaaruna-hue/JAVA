package ControlFlowStatements;

public class nestedIf {
    public static void main(String[] args) {
        int a=25;
        if(a>0)
        {
            if(a%5==0)
            {
                System.out.println("It is multiple of 5.");
            }
           System.out.println("It is a positive number.");
        }
    }
}
