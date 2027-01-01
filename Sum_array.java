import java.util.*;
public class Sum_array {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size:");
        int n=sc.nextInt();
        int []arr =new int[n];
        System.out.println("enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum =sum+arr[i];
        }
        System.out.println("sum is "+sum);
        System.out.println("average is "+(sum/n));
        sc.close();
    }
}
