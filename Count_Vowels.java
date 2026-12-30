import java.util.Scanner;
public class Count_Vowels {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your string:");
        String s=sc.nextLine().toLowerCase();
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a' ||ch=='e'||ch=='i' ||ch=='o' ||ch=='u'){
                count++;
            }
        }
        System.out.println("count of vowels is "+count);

        sc.close();
    }
}
