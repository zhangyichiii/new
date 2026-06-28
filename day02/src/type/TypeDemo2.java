package type;

public class TypeDemo2 {
    public static void main(String[] args) {
        System.out.println(calc(1, 2, 3.0, 'a'));
        System.out.println(calc2((byte)1, (byte)2));
        System.out.println(cals3((byte)1, (byte)2));
    }

    public static double calc(int a, int b, double c, char r){
        return a + b + c + r;
    }

    public static int calc2(byte a, byte b){
        return a + b;
    }

    public static byte cals3(byte a, byte b){
        return (byte)(a + b);
    }
}
