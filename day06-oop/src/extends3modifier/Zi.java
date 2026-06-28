package extends3modifier;

import extends2modifier.Fu;

public class Zi extends Fu {
    public void show(){
//        privateMethod();
//        method();
        protectedMethod();
        publicMethod();
        System.out.println("子类中的方法");
    }
}
