package scanner;

import java.util.Scanner;

public class ScannerDemo1 {

    public static void main(String[] args) {
        printInfo();
    }
    //需求：定义一个方法，让用户键盘输入用户名称和年龄，并打印输出

    public static void printInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名称：");
        String name = sc.next();
        System.out.println("请输入用户年龄：");
        int age = sc.nextInt();
        System.out.println("用户名称是：" + name + "，用户年龄是：" + age);
    }

}
