package mypack;
import static java.lang.Math.*;
public class Import {
    public static void main(String[] args) {
        System.out.println("power function "+Math.pow(2,2));//Here no need of Math. beacause we have already imported Java Math package
        System.out.println("Maximum:"+max(2,3));
    }
}
