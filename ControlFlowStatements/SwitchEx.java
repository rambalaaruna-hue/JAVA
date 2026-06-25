package ControlFlowStatements;

public class switchex {
    public static void main(String[] args) {
        int a=3;
        switch(a)
        {
            case 1:
            System.out.println("You are in case 1.");
            break;
            case 2:
            System.out.println("You are in case 2.");
            break;
            case 3:
            System.out.println("You are in case 3.");
            break;
            case 4:
            System.out.println("You are in case 4.");
            break;
            default:
            System.out.println("No such case is available.");
            
        }
    }
}

//Here if you remove break statement at case 3 & case 4 ,then it will executes case3,4 and default statements.