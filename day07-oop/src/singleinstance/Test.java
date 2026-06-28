package singleinstance;

//单例类
public class Test {
    public static void main(String[] args) {
//        A a1=A.a;
//        A a2=A.a;
//        System.out.println(a1==a2);
        A a1= A.getInstance();
        A a2= A.getInstance();
        System.out.println(a1==a2);

        System.out.println("======================");

        B b1=B.getInstance();
        B b2=B.getInstance();
        System.out.println(b1==b2);
    }
}
