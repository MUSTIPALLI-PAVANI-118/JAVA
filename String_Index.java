import java.util.Scanner;
public class String_Index{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string:");
        String s=sc.nextLine();
        for(int i=0;i<s.length();i++){
            System.out.println(i +" index letter is "+s.charAt(i));
        }
        sc.close();
    }
}