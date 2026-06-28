package operator;

public class OperatorDemo5 {
    public static void main(String[] args){
        print(10, 5);
        print(59);
        print(10, 5, 10);

    }

    public static void print(int a, int b){
        int max = a>b?a:b;
        System.out.println(max);
    }

    public static void print(int score){
        String result = score>=60?"通过":"未通过";
        System.out.println(result);
    }

    public static void print(int a, int b, int c){
        int max = a>b?a:b;
        max = max>c?max:c;
        System.out.println(max);
    }

    //嵌套
    public static void print(int a, int b, int c, int d){
        int max=a>b?a>c?a:c:b>c?b:c;
        System.out.println(max);
    }
}
