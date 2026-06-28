package javabean;

public class Test {
    public static void main(String[] args) {
        //目标：搞清楚实体类是什么？搞清楚其基本作用和应用场景
        //实体类的基本作用：创建它的对象，存储数据（封装数据）
        Student s1 = new Student(11, 12, 18,"张三");
        System.out.println(s1.getName());
        System.out.println(s1.getAge());

        Student s2 = new Student(12, 13, 19,"lisi");
        System.out.println(s2.getName());
        System.out.println(s2.getAge());
        //创建一个学生操作对象
        StudentOperator operator = new StudentOperator(s2);
        operator.printTotalScore();
        operator.printAvgScore();
    }
}
