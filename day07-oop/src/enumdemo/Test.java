package enumdemo;

public class Test {
    public static void main(String[] args){
        A a1=A.X;
        System.out.println(a1);

        System.out.println(a1.name());
        System.out.println(a1.ordinal());
    }
}
