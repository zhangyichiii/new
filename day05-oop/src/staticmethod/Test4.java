package staticmethod;

public class Test4 {

    public static int count = 100;
    public static void main(String[] args){
        //目标：搞清楚静态方法，实例方法访问的几点注意事项

    }

    private String name;

    public void run(){
    }

    public static void printHelloWorld2(){
        System.out.println("HelloWorld");
    }
    //1、静态方法中可以直接访问静态成员，不可以直接访问实例成员

    public static void printHelloWorld(){
        System.out.println(count);
        printHelloWorld2();
//        System.out.println(name);
//        run();
//        System.out.println(this);
    }

    //实例方法中可以直接访问静态成员，也可以直接访问实例成员
    public void go(){
        System.out.println(count);
        printHelloWorld2();
        System.out.println(name);
        run();
        System.out.println(this);
    }
    //静态方法中不可以直接访问实例成员，不可以直接访问this

}
