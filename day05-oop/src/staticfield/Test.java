package staticfield;

public class Test {
    public static void main(String[] args){
        Student.name = "lisi";
        System.out.println(Student.name);
        Student s1 = new Student();
        s1.name = "wangwu";
        Student s2 = new Student();
        s2.name = "zhangsan";

        System.out.println(s1.name);
        System.out.println(Student.name);

        //实例变量
        s1.age=23;
        s2.age=18;
        System.out.println(s1.age);
        //System.out.println(Student.age);//报错
        //类变量：静态变量，属于类
        //实例变量：普通变量，属于某个对象
    }
}
