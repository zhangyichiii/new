package type;

public class TypeDemo1 {
    public static void main(String[] args){
        byte a = 12;
        print(a);

        print2(a);

        int i=20;
        byte j = ( byte ) i;

        print3(j);

        int m =1500;
        byte n = ( byte ) m;
        print3(n);// 出现数据溢出
    }

    public static void print(int b){
        System.out.println(b);
    }

    public static void print2(double c){
        System.out.println(c);
    }
    //类型小的可以赋给类型大的，但是反过来不可以

    public static void print3(byte d){
        System.out.println(d);
    }
}
