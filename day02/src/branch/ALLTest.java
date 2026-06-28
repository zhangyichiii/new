package branch;

import java.util.Scanner;

public class ALLTest {
    public static void main(String[] args) {
        //目标：完成健康计算器的功能

        //1. 获取用户输入(身高，体重，性别，年龄)

        Scanner sc = new Scanner (System.in);

        System.out.println("请输入身高：");
        double height = sc.nextDouble();

        System.out.println("请输入体重：");
        double weight = sc.nextDouble();

        System.out.println("请输入性别：");
        char sex = sc.next().charAt(0);

        System.out.println("请输入年龄：");
        int age = sc.nextInt();

        //2. 计算BMI
        double bmi = weight / (height * height);
        System.out.println("BMI：" + bmi);
        //3. 判断BMR
        if (sex == '男') {
            System.out.println("BMR：" + (13.7 * weight + 5 * height - 6.8 * age + 66));
        }
        else {
            System.out.println("BMR：" + (9.6 * weight + 1.8 * height - 4.7 * age + 655));
        }
        //4. 判断结果
        if (bmi < 18.5) {
            System.out.println("过轻");
        }
        else if (bmi < 25) {
            System.out.println("正常");
        }
        else if (bmi < 28) {
            System.out.println("过重");
        }
        else if (bmi < 32) {
            System.out.println("肥胖");
        }
        else {
            System.out.println(" severely obese");
        }
        sc.close();
    }
}
