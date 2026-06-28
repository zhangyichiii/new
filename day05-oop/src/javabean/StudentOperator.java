package javabean;

public class StudentOperator {
    private Student s;

    public StudentOperator(){

    }
    public StudentOperator(Student s){
        this.s = s;
    }
    public void printTotalScore(){
        System.out.println(s.getName()+"的总成绩是："+(s.getCinese()+s.getMath()));
    }
    //打印一个学生平均成绩
    public void printAvgScore(){
        System.out.println(s.getName()+"的平均成绩是："+(s.getCinese()+s.getMath())/2);
    }
}
