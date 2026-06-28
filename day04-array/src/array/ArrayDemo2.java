package array;

import java.util.Scanner;

public class ArrayDemo2 {
    public static void main(String[] args) {
        //动态初始化
        inputScore();
    }

    //设计一个方法录入学生成绩
    public static void inputScore(){
        double[] scores = new double [8];
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<scores.length ; i++){
            System.out.println("请输入第"+(i+1)+"个学生的成绩：");
            scores[i]=sc.nextDouble();
        }
        System.out.println("录入完毕！");

        double allScore =0.0;
        for(int i=0; i<scores.length; i++){
            double score=scores[i];
            allScore+= score;
        }
        System.out.println("平均分：" + (allScore / scores.length));
    }
}
