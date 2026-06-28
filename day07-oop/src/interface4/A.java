package interface4;

public interface A {
    public default void go(){
        System.out.println("==go方法执行了==");
        run();
    }//普通实例方法

    //私有实例方法
    private void run(){
        System.out.println("==run方法执行了==");
    }

    //只能使用当前接口调
    static void show(){
        System.out.println("==show方法执行了==");
    }
}
