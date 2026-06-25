//Multidemensional Array(2-demensional array here)

public class Array4 {
    public static void main(String[] args) {
        int a[][]={{78,88},{45,55},{1,3}};
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.println("a[" +i+ "][" +j+ "]=" +a[i][j]);
            }
        }
    }
}
