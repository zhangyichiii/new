package interface5;

public class Test {
    public static void main(String[] args) {
        D d = new D();
        d.show1();
        d.show2();
        d.show3();

        Dog dog =new Dog();
        dog.show();
    }
}

interface A{
    void show1();
}

interface B{
    void show2();
}

interface C{
    void show3();
}

class D implements A, B, C{

    @Override
    public void show1() {
        System.out.println("show1方法执行了");
    }

    @Override
    public void show2() {
        System.out.println("show2方法执行了");
    }

    @Override
    public void show3() {
        System.out.println("show3方法执行了");
    }
}

interface A1{
    void show();
}

interface B1{
    void show();
}

interface C1 extends A1, B1{
    @Override
    void show();//支持多实现
}

interface A2{
    default void show(){
        System.out.println("A2的show方法执行了");
    }


}

class Animal{
    public void show(){
        System.out.println("Animal的show方法执行了");//与接口冲突时优先用父类方法
    }
}

class Dog extends Animal implements A2{
    public void show(){
        show();
        A2.super.show();//很偏的语法
    }
}

interface A3{
    default  void show(){
        System.out.println("A3的show方法执行了");
    }
}

interface B3{
    default void show(){
        System.out.println("B3的show方法执行了");
    }
}

class Dog2 implements A3, B3{
    @Override
    public void show(){
        A3.super.show();//偏
        B3.super.show();//偏
    }
}