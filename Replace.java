import java.util.Scanner;
public class Replace {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string:");
        String s=sc.nextLine();
        String result="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch == ' '){
                result = result+'_';
            }
            else{
                result += ch;
            }
        }
        System.out.println("Result:"+result);
        sc.close();
    }
}
