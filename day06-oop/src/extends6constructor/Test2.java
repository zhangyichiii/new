package extends6constructor;

import extends1demo.Teacher;

public class Test2 {
    public static void main(String [] args){
        extends1demo.Teacher t=new Teacher("deli", "java", '男');
        System.out.println(t.getName());
        System.out.println(t.getCourse());
    }
}
