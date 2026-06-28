package constructor;

public class Test {
    public static void main(String[] args) {
        //1.立刻调用对象2.调用无参构造器
        Student s1 = new Student();
        Student s2 = new Student("张三");

        System.out.println("===========");
        Student t1 = new Student();
        t1.name="zhang";
        t1.age=18;
        t1.sex='男';
        System.out.println(t1.name+" "+t1.age+" "+t1.sex);

        Student t2 = new Student("lisi",18,'女');
        System.out.println(t2.name+" "+t2.age+" "+t2.sex);
    }
}
