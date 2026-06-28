package extends6constructor;

import extends1demo.Teacher;

public class Test {
    public static void main(String[] args){
        extends1demo.Teacher t = new Teacher("dlei", '男');
        t.setName("张三");
        t.setSex('男');
        t.setCourse("java");
        System.out.println(t.getName()+"\t"+t.getSex()+"\t"+t.getCourse());
    }
}
