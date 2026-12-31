import java.util.*;
public class Enhnced {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size:");
        int n=sc.nextInt();
        System.out.println("enter array elements:");
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int even =0;
        int odd=0;
        for(int i:arr) {
            if(i%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("even numbers count is "+even);
        System.out.println("odd numbers count is "+odd);
        sc.close();
    }
}
