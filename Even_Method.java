public class Even_Method {
    static int even(int a){
        if(a%2==0){
            return a;
        }
        else{
            return -1;
        }
    }
    public static void main(String[]args){
        int result=even(2);
        System.out.println(result);
    }
}
