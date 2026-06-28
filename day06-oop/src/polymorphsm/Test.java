package polymorphsm;

public class Test {
    public static void main(String[] args){

        Animal a1=new Wolf();
        a1.run();//行为多态
        System.out.println(a1.name);//变量没有多态
        Animal a2=new Wugui();
        a2.run();
        System.out.println(a2.name);
    }
}
