public class Local_Variable {
    static void method1(){
        int num1=10;
        System.out.println("method1 number:"+num1);
    }
    static void method2(){
        int num2=100;
        System.out.println("method2 number:"+num2);
    }
    public static void main(String[]args){
        method1();
        method2();
    }
}
