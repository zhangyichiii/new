package polymorphsm3;

public class Test {
    public static void main(String[] args){
        Animal a1=new Wolf();
        a1.run();
        //a1.eat();//多态下无法调用子类特有方法
        Wolf w= (Wolf) a1;
        if(a1 instanceof Wolf){
            w.eat();
        }
    }
}
