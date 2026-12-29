import java.util.Scanner;
public class Immutability {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        String modified="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='s'){
                modified +='p';
            }
            else{
                modified +=ch;
            }
        }
        System.out.println("original is:"+s);
        System.out.println("modified is:"+modified);
        sc.close();
    }
}
