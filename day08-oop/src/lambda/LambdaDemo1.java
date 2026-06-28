package lambda;

public class LambdaDemo1 {
    public static void main(String [] args){
        Animal a1=new Animal(){
            @Override
            public void cry() {
                System.out.println("会叫");
            }
        };
        a1.cry();
        System.out.println("----------");
        Swim s1=new Swim(){
            @Override
            public void swimming() {
                System.out.println("会游泳");
            }
        };
        s1.swimming();
        System.out.println("----------");

        Swim s2 =()->{//只能简化函数式接口
            System.out.println("会游泳");
        };
        s2.swimming();
    }
}

abstract class Animal{
    public abstract void cry();
}

@FunctionalInterface
interface Swim{
    void swimming();
}
