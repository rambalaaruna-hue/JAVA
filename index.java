import java.util.*;
public class index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }
        System.out.println("Sum:" + sum);
        int max = arr[0];
        for(int i = 1;i < n;i++){
            if(arr[i] > max){
            max = arr[i];
        } 
    }
    System.out.println("maximum:" + max);
    
  }
}

