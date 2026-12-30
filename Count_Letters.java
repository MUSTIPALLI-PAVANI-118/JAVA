import java.util.*;
public class Count_Letters {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        int letters=0;
        int digits=0;
        int spaces=0;
        int others=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                letters++;
            }
            else if(Character.isDigit(ch)){
                digits++;
            }
            else if(Character.isWhitespace(ch)){
                spaces++;
            }
            else{
                others++;
            }
        }
        System.out.println("letters is "+letters);
        System.out.println("digits is "+digits);
        System.out.println("spaces is "+spaces);
        System.out.println("others is "+others);
        sc.close();
    }
}
