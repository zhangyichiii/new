package abstract3;

public abstract class People {
    public void write(){
        System.out.println("写代码");
        writeMain();
        System.out.println("写代码结束");
    }

    public abstract void writeMain();
}
