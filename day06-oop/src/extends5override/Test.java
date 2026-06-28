package extends5override;

public class Test {
    public static void main(String[] args){

    }
}

class Zi extends Animal{
    //方法重写：方法名称，形参列表必须一致。这个方法就是重写
    @Override//方法重写的校验注解（标志），要求方法名称与被重写内容一致
    public void cry(){//这里的权限要求比父类更大或一样，返回值类型要更小或一样
        System.out.println("喵喵叫---");
    }
}

class Animal{
    public void cry(){
        System.out.println("动物会叫---");
    }
}