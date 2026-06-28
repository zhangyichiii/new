package abstract1;

public abstract class A {
    private String name;
    private int age;

    public A(){}

    public A(String name,int age){
        this.name=name;
        this.age=age;
    }

    public abstract void show();

}
