import java.util.*;
public class Full_Name {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your full name:");
        String name=sc.nextLine();
        if(name.isEmpty()){
            System.out.println("invalid input");
        }
        else{
            System.out.println("length is "+name.length());
            System.out.println("first character is "+name.charAt(0));
        }
        sc.close();
    }
}
