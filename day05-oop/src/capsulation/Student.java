package capsulation;

public class Student {
    String name;
    //使用private关键字此时成员变量,其他地方不能访问
    private int age;
    private double chinese;
    private double math;

    public void setAge(int age){
        if(age>0&&age<100){
            this.age=age;
        }
        else{
            System.out.println("年龄输入错误");
        }
    }

    public int getAge(){
        return age;
    }

    public void setScore(double chinese,double math){
        this.chinese=chinese;
        this.math=math;
    }

    public void printScore(){
        System.out.println(name+"的语文成绩是："+chinese);
        System.out.println(name+"的数学成绩是："+math);
    }
    public void printAllScore(){
        System.out.println(name+"的语文成绩是："+chinese);
        System.out.println(name+"的数学成绩是："+math);
    }

    public void printAvederageScore(){
        System.out.println(name+"的平均成绩是："+(chinese+math)/2);
    }
}
