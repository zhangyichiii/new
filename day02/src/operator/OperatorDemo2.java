package operator;

public class OperatorDemo2 {
    public static void main(String[] args) {
        print(10);
        print2(10);
    }

    //定义一个方法，接受一个参数
    public static void print(int a) {
        a++;
        ++a;
        System.out.println(a);

        a--;
        --a;
        System.out.println(a);
    }

    public static void print2(int a){
        int b = a++;
        System.out.println(a);
        System.out.println(b);

        int c = ++a;
        System.out.println(a);
        System.out.println(c);
    }
}
