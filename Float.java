import java.util.Scanner;
public class Float {
  public static void main(String[]args){

    Scanner sc=new Scanner(System.in);
    System.out.print("enter var1 in range of 1.00 to 1000.00 only two digits after decimal:");
    float var1=sc.nextFloat();
    System.out.print("enter var2 in range of 1.00 to 1000.00 only two digits after decimal:");
    float var2=sc.nextFloat();
    float ans=var1*var2;
    System.out.println("result upto 4 decimals is  "+ans);
    sc.close();
  }
}
