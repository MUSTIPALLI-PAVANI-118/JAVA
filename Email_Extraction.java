import java.util.Scanner;
public class Email_Extraction {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter email:");
        String mail=sc.nextLine();
        String username="";
        boolean found=false;
        for(int i=0;i<mail.length();i++){
            char ch=mail.charAt(i);
            if(ch=='@'){
                found=true;
                break;
            }
            username += ch;
        }
        if(found==false){
            System.out.println("not a valid mail missing of character @");
        }
        else{
            System.out.println("user name is "+username);
        }
        sc.close();
    }
}
