import java.util.Arrays;
import java.util.Scanner;
public class Revrse_array {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size:");
        int n=sc.nextInt();
        System.out.println("enter array elements:");
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int left=0,right=arr.length-1;left<right;left++,right--){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
        }
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
