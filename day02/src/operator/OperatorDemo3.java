package operator;

public class OperatorDemo3 {
    public static void main(String[] args) {
        receive(10);
        print();
    }
    //需求：收红包
    public static void receive(int b){
        int a = 100;
        a += b;
        System.out.println(a);

        byte a1 = 10;
        byte b2 = 20;
        a1 += b2;//扩展运算符自带强制类型转换
        System.out.println(a1);
    }

    public static void print(){
        int a =10;
        a-=5;
        System.out.println(a);

        int b=10;
        b*=5;
        System.out.println(b);

        int c=10;
        c/=5;
        System.out.println(c);

        int d=10;
        d%=5;
        System.out.println(d);
        //都具有强制类型转换
    }
}
