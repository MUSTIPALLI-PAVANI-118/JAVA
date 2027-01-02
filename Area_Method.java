import java.util.Scanner;
public class Area_Method {
    static double area(double length,double width){
        return length*width;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length and width:");
        double length =sc.nextDouble();
        double width=sc.nextDouble();
        double result_area=area(length,width);
        System.out.println("area of rectangle is "+result_area);
        sc.close();
    }
}
