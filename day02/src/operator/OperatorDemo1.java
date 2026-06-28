package operator;

public class OperatorDemo1 {


    public static void main(String[] args) {
        print(10, 5);
        print2();
    }

    public static void print(int a, int b){
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
    }

    public static void print2(){
        int a = 10;
        System.out.println("abc"+ a);
        System.out.println(a + 5);
        System.out.println("abc" + a + "def");
    }
}
