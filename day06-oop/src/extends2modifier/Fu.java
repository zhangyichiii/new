package extends2modifier;

public class Fu {
    private void privateMethod(){
        System.out.println("父类中的private方法");
    }

    void method(){
        System.out.println("父类中的方法");
    }

    protected void protectedMethod(){
        System.out.println("父类中的protected方法");
    }

    public void publicMethod(){
        System.out.println("父类中的public方法");
    }

    public static void main(String[] args){
        Fu fu = new Fu();
        fu.privateMethod();
        fu.method();
        fu.protectedMethod();
        fu.publicMethod();
    }
}
