package finlademo1;

public class FinalDemo1 {
    public final static String SCHOOL_NAME="杭州电子";

    private final String name="张三";
    public static void main(String [] args){
        //局部变量
        final double rate=3.14;

        buy(8);

        FinalDemo1 f=new FinalDemo1();
        System.out.println(f.name);
//        f.name="李四";//第二次赋值

        final int a=20;
        int[] arr={11,22,33,44};
//        arr=new int[]{11,22,33,44};//第二次赋值
        arr[2]=66;
    }

    public static void buy(final double z){
//        z=0.1;//第二次赋值
        System.out.println(z);
    }
}

//类不能被继承
final class A{}

class C{
    public final void show(){
        System.out.println("show方法被执行");
    }
}

class D extends C{
//    @Override
//    public void show(){
//        System.out.println("show方法被执行");
//    }
}
