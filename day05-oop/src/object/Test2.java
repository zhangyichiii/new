package object;

public class Test2 {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name="张三";
        s1.chinese=90;
        s1.math=80;
        s1.print();

        Student s2 = new Student();
        s2.name="王五";
        s2.chinese=80;
        s2.math=90;
        s2.print();
    }
}
