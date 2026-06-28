package staticmethod;

public class Test {
    public static void main(String[] args){
        Student.printHelloWorld();
        Student s1 = new Student();
        s1.printHelloWorld();

        s1.setScore(59.5);
        s1.printPass();

        //规范：如果这个方法只是为了做一个功能，且不需要直接访问对象的数据，这个方法直接定义为静态方法

    }
}
