package operator;

public class OperatorDemo4 {
    public static void main(String[] args){
        print(10, 5);
        print(10.5, 10.5);
    }

    public static void print(int a, int b){
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a!=b);
    }

    public static void print(double a, double b){
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a!=b);
    }
}
