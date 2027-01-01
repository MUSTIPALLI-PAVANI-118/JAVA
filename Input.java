import java.util.Arrays;
import java.util.Scanner;
public class Input {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int[]arr=new int[n];
        System.out.println("enter array elements ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array is :"+Arrays.toString(arr));
        sc.close();
    }
}
