package object;

public class Test {
    public static void main(String[] args){
        star s1 = new star();
        s1.name = "张三";
        s1.age = 18;
        s1.gender = "男";
        s1.height = 1.75;
        s1.weight = 75.0;
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.gender);
        System.out.println(s1.height);
        System.out.println(s1.weight);

        star s2 = new star();
        s2.name = "王五";
        s2.age = 19;
        s2.gender = "女";
        s2.height = 1.65;
        s2.weight = 55.0;
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.gender);
        System.out.println(s2.height);
        System.out.println(s2.weight);
    }
}
