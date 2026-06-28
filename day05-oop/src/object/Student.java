package object;

public class Student {
    String name;
    double chinese;
    double math;
    //对数据的处理放到通一个类中

    public void print(){
        System.out.println(name+"的语文成绩是"+chinese);
        System.out.println(name+"的数学成绩是"+math);
    }
}
