package interface1;

public class Test{
    public static void main(String[] args) {
        System.out.println(A.SCHOOL_NAME);
    }
}

//实现类实现多个接口,必须重写多个接口的抽象方法
class C implements B , A{

    @Override
    public void run() {

    }

    @Override
    public String go() {
        return "";
    }

    @Override
    public void play() {

    }
}
