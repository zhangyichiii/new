package array;

public class ArrayDemo1 {
    public static void main(String[] args) {
        callStudent();
    }

    //我是一名java初学者，请帮我开发一个随机点名的方法，假设有15名学生
    public static void callStudent(){
        String[] students = {"小王","小李","小张","小赵","小钱","小孙","小李","小王","小王","小王","小王","小王","小王","小王"};
        int index = (int)(Math.random()*students.length);
        String name = students[index];
        System.out.println(name);
        System.out.println(students.length);
    }
}
