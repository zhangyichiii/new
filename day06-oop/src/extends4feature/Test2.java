package extends4feature;

public class Test2 {
    public static void main(String[] args){
        Zi zi = new Zi();
        zi.show();
    }
}

class Fu{
    String name = "fu的name";

    public void run(){
        System.out.println("fu类的方法");
    }
}

class Zi extends Fu{
    String name = "zi的name";
    public void show(){
        String name = "show的name";
        System.out.println(name);//show的name
        System.out.println(this.name);//zi的name//默认使用子类
        System.out.println(super.name);//fu的name

        run();//zi类
        super.run();//继承fu类
    }

    public void run(){
        System.out.println("zi类的run方法");
    }
}