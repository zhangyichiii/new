package singleinstance;

public class A {
    public static A a = new A();

    private A(){}

    public static A getInstance(){
        return a;
    }
}
