package extends4feature;

//只能有一个public类
public class Test {
    public static void main(String[] args){
        A a = new A();
    }
}
//只支持单继承
class A{}

class B extends A{ }

//class C extends A,B{}
