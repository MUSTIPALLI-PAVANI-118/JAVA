import java.util.Scanner;
public class Compare_Strings {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string1:");
        String s1=sc.nextLine();
        System.out.println("enter string2:");
        String s2=sc.nextLine();
        System.out.println("equality case "+s1.equals(s2));
        System.out.println("equality ignoring case:"+s1.equalsIgnoreCase(s2));
        sc.close();
    }
}
