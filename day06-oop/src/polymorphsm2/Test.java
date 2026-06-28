package polymorphsm2;

import polymorphsm.Animal;
import polymorphsm.Wolf;

public class Test {
    public static void main(String[] args){
        Animal a1=new Wolf();
        a1.run();
        //a1.eat();//多态下无法调用子类特有方法
        ((Wolf)a1).eat();
    }
}
